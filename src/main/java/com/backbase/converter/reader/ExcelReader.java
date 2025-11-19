package com.backbase.converter.reader;

import com.backbase.converter.model.Resource;
import com.backbase.converter.model.BusinessFunction;
import com.backbase.converter.model.Privilege;
import com.backbase.converter.model.PermissionDescription;
import com.backbase.converter.model.UserTypePermission;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

/**
 * Class for reading data from Excel files (.xlsx, .xls)
 */
public class ExcelReader {
    private static final Logger logger = LoggerFactory.getLogger(ExcelReader.class);

    /**
     * Read Resources from Identity Management sheet
     * 
     * @param filePath path to Excel file
     * @return list of Resources
     */
    public List<Resource> readResourcesFromIdentityManagement(String filePath) {
        return readResourcesFromIdentityManagement(filePath, "Entitlements.");
    }

    /**
     * Read Resources from specific sheet
     * 
     * @param filePath path to Excel file
     * @param sheetName name of sheet to read
     * @return list of Resources
     */
    public List<Resource> readResourcesFromIdentityManagement(String filePath, String sheetName) {
        List<Resource> resources = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = createWorkbook(filePath, fileInputStream);
            
            logger.info("Starting to read Excel file: {}, Sheet: {}", filePath, sheetName);
            
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.error("Sheet not found: {}", sheetName);
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            Resource currentResource = null;
            BusinessFunction currentBusinessFunction = null;
            Privilege currentPrivilege = null;
            PermissionDescription currentPermissionDescription = null;
            
            // Map to group privileges with same privilege name
            Map<String, Privilege> privilegeMap = new HashMap<>();
            // Map to group permission descriptions with same privilege name + description
            Map<String, PermissionDescription> permissionDescriptionMap = new HashMap<>();

            // Skip header (first 3 rows - rows 0, 1, 2)
            for (int i = 3; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                
                if (row == null) {
                    continue;
                }

                // Read columns
                String resourceName = getCellValue(row.getCell(0)); // Column A
                String businessFunctionName = getCellValue(row.getCell(1)); // Column B
                String functionId = getCellValue(row.getCell(2)); // Column C
                String privilegeName = getCellValue(row.getCell(3)); // Column D
                String description = getCellValue(row.getCell(4)); // Column E
                String userType = getCellValue(row.getCell(5)); // Column F
                String viewOnly = getCellValue(row.getCell(6)); // Column G
                String input = getCellValue(row.getCell(7)); // Column H
                String authorise = getCellValue(row.getCell(8)); // Column I
                String employee = getCellValue(row.getCell(9)); // Column J
                String admin = getCellValue(row.getCell(10)); // Column K

                // Process Resource (column A)
                if (!resourceName.isEmpty() && !resourceName.trim().isEmpty()) {
                    // Save previous resource to list
                    if (currentResource != null) {
                        resources.add(currentResource);
                    }
                    // Create new resource
                    currentResource = new Resource(resourceName.trim());
                    currentBusinessFunction = null;
                    currentPrivilege = null;
                    currentPermissionDescription = null;
                    privilegeMap.clear();
                    permissionDescriptionMap.clear();
                    logger.debug("Created new Resource: {}", resourceName);
                }

                // Process Business Function (column B)
                if (!businessFunctionName.isEmpty() && !businessFunctionName.trim().isEmpty()) {
                    currentBusinessFunction = new BusinessFunction(businessFunctionName.trim(), functionId.trim());
                    if (currentResource != null) {
                        currentResource.addBusinessFunction(currentBusinessFunction);
                    }
                    currentPrivilege = null;
                    currentPermissionDescription = null;
                    privilegeMap.clear();
                    permissionDescriptionMap.clear();
                    logger.debug("Created new Business Function: {} (ID: {})", businessFunctionName, functionId);
                }

                // Process Privilege (column D - only when privilegeName exists)
                if (!privilegeName.isEmpty() && !privilegeName.trim().isEmpty()) {
                    // Create key to group privilege (by privilege name only)
                    String privilegeKey = privilegeName.trim();
                    
                    // Check if this privilege already exists
                    if (!privilegeMap.containsKey(privilegeKey)) {
                        // Create new privilege
                        currentPrivilege = new Privilege(privilegeName.trim());
                        privilegeMap.put(privilegeKey, currentPrivilege);
                        
                        if (currentBusinessFunction != null) {
                            currentBusinessFunction.addPrivilege(currentPrivilege);
                        }
                        logger.debug("Created new Privilege: {}", privilegeName);
                    } else {
                        // Use existing privilege
                        currentPrivilege = privilegeMap.get(privilegeKey);
                    }
                }
                
                // Process PermissionDescription (column E - when description exists)
                if (!description.isEmpty() && !description.trim().isEmpty() && currentPrivilege != null) {
                    // Create key to group permission description (privilege name + description)
                    String permDescKey = currentPrivilege.getPrivilegeName() + "|" + description.trim();
                    
                    // Check if this permission description already exists
                    if (!permissionDescriptionMap.containsKey(permDescKey)) {
                        // Create new permission description
                        currentPermissionDescription = new PermissionDescription(description.trim());
                        permissionDescriptionMap.put(permDescKey, currentPermissionDescription);
                        
                        currentPrivilege.addPermissionDescription(currentPermissionDescription);
                        logger.debug("Created new PermissionDescription: {}", description);
                    } else {
                        // Use existing permission description
                        currentPermissionDescription = permissionDescriptionMap.get(permDescKey);
                    }
                }
                
                // Process UserTypePermission (always create new for each row with userType)
                if (!userType.isEmpty() && !userType.trim().isEmpty() && currentPermissionDescription != null) {
                    UserTypePermission permission = new UserTypePermission(userType.trim());
                    permission.setViewOnly(parseYesNo(viewOnly));
                    permission.setInput(parseYesNo(input));
                    permission.setAuthorise(parseYesNo(authorise));
                    permission.setEmployee(parseYesNo(employee));
                    permission.setAdmin(parseYesNo(admin));
                    permission.setBusinessFunctionName(
                        !Objects.isNull(currentBusinessFunction)
                            ? currentBusinessFunction.getBusinessFunctionName()
                            : null
                    );
                    permission.setFunctionId(
                        !Objects.isNull(currentBusinessFunction)
                            ? currentBusinessFunction.getFunctionId()
                            : null
                    );
                    permission.setPrivilegeName(
                        !Objects.isNull(currentPrivilege)
                            ? currentPrivilege.getPrivilegeName()
                            : null
                    );
                    
                    currentPermissionDescription.addUserTypePermission(permission);
                    logger.debug("Added UserTypePermission: {} to PermissionDescription", userType);
                }
            }

            // Save last resource
            if (currentResource != null) {
                resources.add(currentResource);
            }

            workbook.close();
            logger.info("Successfully read {} Resources from Excel file", resources.size());

        } catch (IOException e) {
            logger.error("Error reading Excel file: {}", filePath, e);
            throw new RuntimeException("Cannot read Excel file: " + filePath, e);
        }

        return resources;
    }

    /**
     * Get cell value, handling different data types
     *
     * @param cell cell from Excel
     * @return cell value as String
     */
    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        String value = "";
        switch (cell.getCellType()) {
            case STRING:
                value = cell.getStringCellValue();
                break;
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    value = cell.getDateCellValue().toString();
                } else {
                    double numValue = cell.getNumericCellValue();
                    // Check if it's an integer
                    if (numValue == Math.floor(numValue)) {
                        value = String.valueOf((long) numValue);
                    } else {
                        value = String.valueOf(numValue);
                    }
                }
                break;
            case BOOLEAN:
                value = String.valueOf(cell.getBooleanCellValue());
                break;
            case FORMULA:
                value = cell.getCellFormula();
                break;
            case BLANK:
                value = "";
                break;
            default:
                value = "";
        }

        // Remove NBSP (Non-Breaking Space) and other special whitespace characters
        return value.replace('\u00A0', ' ').trim();
    }

    /**
     * Create Workbook based on file format
     *
     * @param filePath file path
     * @param fileInputStream input stream
     * @return Workbook object
     * @throws IOException if error occurs
     */
    private Workbook createWorkbook(String filePath, FileInputStream fileInputStream) throws IOException {
        if (filePath.endsWith(".xlsx")) {
            return new XSSFWorkbook(fileInputStream);
        } else if (filePath.endsWith(".xls")) {
            return new HSSFWorkbook(fileInputStream);
        } else {
            throw new IllegalArgumentException("File is not an Excel file: " + filePath);
        }
    }

    /**
     * Parse Yes/No value to Boolean
     * 
     * @param value string value
     * @return true if "Yes", false if "No" or empty, null if undetermined
     */
    private Boolean parseYesNo(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        String trimmed = value.trim().toLowerCase();
        if (trimmed.equals("yes")) {
            return true;
        } else if (trimmed.equals("no")) {
            return false;
        }
        return false;
    }
}
