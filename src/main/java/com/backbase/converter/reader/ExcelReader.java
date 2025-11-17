package com.backbase.converter.reader;

import com.backbase.converter.model.ExcelData;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class để đọc dữ liệu từ file Excel (.xlsx, .xls)
 */
public class ExcelReader {
    private static final Logger logger = LoggerFactory.getLogger(ExcelReader.class);

    /**
     * Đọc dữ liệu từ file Excel
     *
     * @param filePath đường dẫn đến file Excel
     * @param hasHeader có header hay không
     * @param sheetIndex index của sheet (bắt đầu từ 0)
     * @return danh sách ExcelData
     */
    public List<ExcelData> readExcel(String filePath, boolean hasHeader, int sheetIndex) {
        List<ExcelData> dataList = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = createWorkbook(filePath, fileInputStream);
            
            logger.info("Bắt đầu đọc file Excel: {}", filePath);
            
            Sheet sheet = workbook.getSheetAt(sheetIndex);
            List<String> headers = new ArrayList<>();

            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                
                if (row == null) {
                    continue;
                }

                // Bước 1: Lấy header từ hàng đầu tiên
                if (i == 0 && hasHeader) {
                    for (int j = 0; j < row.getLastCellNum(); j++) {
                        Cell cell = row.getCell(j);
                        headers.add(getCellValue(cell));
                    }
                    continue;
                }

                // Bước 2: Đọc dữ liệu từ các hàng tiếp theo
                ExcelData excelData = new ExcelData();
                
                for (int j = 0; j < row.getLastCellNum(); j++) {
                    Cell cell = row.getCell(j);
                    String value = getCellValue(cell);
                    
                    if (hasHeader && !headers.isEmpty()) {
                        // Sử dụng header làm key
                        String header = j < headers.size() ? headers.get(j) : "column_" + j;
                        excelData.put(header, value);
                    } else {
                        // Sử dụng index cột làm key
                        excelData.put("column_" + j, value);
                    }
                }
                
                dataList.add(excelData);
            }

            workbook.close();
            logger.info("Đã đọc {} hàng từ file Excel", dataList.size());

        } catch (IOException e) {
            logger.error("Lỗi khi đọc file Excel: {}", filePath, e);
            throw new RuntimeException("Không thể đọc file Excel: " + filePath, e);
        }

        return dataList;
    }

    /**
     * Đọc dữ liệu từ file Excel với sheet đầu tiên
     */
    public List<ExcelData> readExcel(String filePath, boolean hasHeader) {
        return readExcel(filePath, hasHeader, 0);
    }

    /**
     * Đọc dữ liệu từ file Excel với header mặc định
     */
    public List<ExcelData> readExcel(String filePath) {
        return readExcel(filePath, true, 0);
    }

    /**
     * Lấy giá trị từ cell, xử lý các kiểu dữ liệu khác nhau
     *
     * @param cell cell từ Excel
     * @return giá trị cell dưới dạng String
     */
    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    double value = cell.getNumericCellValue();
                    // Kiểm tra xem có phải số nguyên không
                    if (value == Math.floor(value)) {
                        return String.valueOf((long) value);
                    } else {
                        return String.valueOf(value);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    /**
     * Tạo Workbook tùy theo định dạng file
     *
     * @param filePath đường dẫn file
     * @param fileInputStream input stream
     * @return Workbook object
     * @throws IOException nếu có lỗi
     */
    private Workbook createWorkbook(String filePath, FileInputStream fileInputStream) throws IOException {
        if (filePath.endsWith(".xlsx")) {
            return new XSSFWorkbook(fileInputStream);
        } else if (filePath.endsWith(".xls")) {
            return new HSSFWorkbook(fileInputStream);
        } else {
            throw new IllegalArgumentException("File không phải Excel file: " + filePath);
        }
    }

    /**
     * Lấy số lượng sheet trong file Excel
     *
     * @param filePath đường dẫn đến file Excel
     * @return số lượng sheet
     */
    public int getSheetCount(String filePath) {
        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = createWorkbook(filePath, fileInputStream);
            int count = workbook.getNumberOfSheets();
            workbook.close();
            return count;
        } catch (IOException e) {
            logger.error("Lỗi khi lấy số lượng sheet: {}", filePath, e);
            throw new RuntimeException("Không thể lấy thông tin file Excel: " + filePath, e);
        }
    }

    /**
     * Lấy tên các sheet trong file Excel
     *
     * @param filePath đường dẫn đến file Excel
     * @return danh sách tên sheet
     */
    public List<String> getSheetNames(String filePath) {
        List<String> sheetNames = new ArrayList<>();
        
        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = createWorkbook(filePath, fileInputStream);
            
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                sheetNames.add(workbook.getSheetName(i));
            }
            
            workbook.close();
        } catch (IOException e) {
            logger.error("Lỗi khi lấy tên sheet: {}", filePath, e);
            throw new RuntimeException("Không thể lấy thông tin file Excel: " + filePath, e);
        }
        
        return sheetNames;
    }

    /**
     * Đọc Resources từ sheet Identity Management
     * 
     * @param filePath đường dẫn đến file Excel
     * @return danh sách Resource
     */
    public List<Resource> readResourcesFromIdentityManagement(String filePath) {
        return readResourcesFromIdentityManagement(filePath, "Entitlements.");
    }

    /**
     * Đọc Resources từ sheet cụ thể
     * 
     * @param filePath đường dẫn đến file Excel
     * @param sheetName tên sheet cần đọc
     * @return danh sách Resource
     */
    public List<Resource> readResourcesFromIdentityManagement(String filePath, String sheetName) {
        List<Resource> resources = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = createWorkbook(filePath, fileInputStream);
            
            logger.info("Bắt đầu đọc file Excel: {}, Sheet: {}", filePath, sheetName);
            
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.error("Không tìm thấy sheet: {}", sheetName);
                throw new RuntimeException("Không tìm thấy sheet: " + sheetName);
            }

            Resource currentResource = null;
            BusinessFunction currentBusinessFunction = null;
            Privilege currentPrivilege = null;
            PermissionDescription currentPermissionDescription = null;
            
            // Map để nhóm các privilege giống nhau (cùng privilege name)
            Map<String, Privilege> privilegeMap = new HashMap<>();
            // Map để nhóm các permission description giống nhau (cùng privilege name + description)
            Map<String, PermissionDescription> permissionDescriptionMap = new HashMap<>();

            // Bỏ qua header (3 dòng đầu tiên - dòng 0, 1, 2)
            for (int i = 3; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                
                if (row == null) {
                    continue;
                }

                // Đọc các cột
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

                // Xử lý Resource (cột A)
                if (!resourceName.isEmpty() && !resourceName.trim().isEmpty()) {
                    // Lưu resource cũ vào list
                    if (currentResource != null) {
                        resources.add(currentResource);
                    }
                    // Tạo resource mới
                    currentResource = new Resource(resourceName.trim());
                    currentBusinessFunction = null;
                    currentPrivilege = null;
                    currentPermissionDescription = null;
                    privilegeMap.clear();
                    permissionDescriptionMap.clear();
                    logger.debug("Tạo Resource mới: {}", resourceName);
                }

                // Xử lý Business Function (cột B)
                if (!businessFunctionName.isEmpty() && !businessFunctionName.trim().isEmpty()) {
                    currentBusinessFunction = new BusinessFunction(businessFunctionName.trim(), functionId.trim());
                    if (currentResource != null) {
                        currentResource.addBusinessFunction(currentBusinessFunction);
                    }
                    currentPrivilege = null;
                    currentPermissionDescription = null;
                    privilegeMap.clear();
                    permissionDescriptionMap.clear();
                    logger.debug("Tạo Business Function mới: {} (ID: {})", businessFunctionName, functionId);
                }

                // Xử lý Privilege (cột D - chỉ khi có privilegeName)
                if (!privilegeName.isEmpty() && !privilegeName.trim().isEmpty()) {
                    // Tạo key để nhóm privilege (chỉ theo privilege name)
                    String privilegeKey = privilegeName.trim();
                    
                    // Kiểm tra xem privilege này đã tồn tại chưa
                    if (!privilegeMap.containsKey(privilegeKey)) {
                        // Tạo privilege mới
                        currentPrivilege = new Privilege(privilegeName.trim());
                        privilegeMap.put(privilegeKey, currentPrivilege);
                        
                        if (currentBusinessFunction != null) {
                            currentBusinessFunction.addPrivilege(currentPrivilege);
                        }
                        logger.debug("Tạo Privilege mới: {}", privilegeName);
                    } else {
                        // Sử dụng privilege đã tồn tại
                        currentPrivilege = privilegeMap.get(privilegeKey);
                    }
                }
                
                // Xử lý PermissionDescription (cột E - khi có description)
                if (!description.isEmpty() && !description.trim().isEmpty() && currentPrivilege != null) {
                    // Tạo key để nhóm permission description (privilege name + description)
                    String permDescKey = currentPrivilege.getPrivilegeName() + "|" + description.trim();
                    
                    // Kiểm tra xem permission description này đã tồn tại chưa
                    if (!permissionDescriptionMap.containsKey(permDescKey)) {
                        // Tạo permission description mới
                        currentPermissionDescription = new PermissionDescription(description.trim());
                        permissionDescriptionMap.put(permDescKey, currentPermissionDescription);
                        
                        currentPrivilege.addPermissionDescription(currentPermissionDescription);
                        logger.debug("Tạo PermissionDescription mới: {}", description);
                    } else {
                        // Sử dụng permission description đã tồn tại
                        currentPermissionDescription = permissionDescriptionMap.get(permDescKey);
                    }
                }
                
                // Xử lý UserTypePermission (luôn tạo mới cho mỗi dòng có userType)
                if (!userType.isEmpty() && !userType.trim().isEmpty() && currentPermissionDescription != null) {
                    UserTypePermission permission = new UserTypePermission(userType.trim());
                    permission.setViewOnly(parseYesNo(viewOnly));
                    permission.setInput(parseYesNo(input));
                    permission.setAuthorise(parseYesNo(authorise));
                    permission.setEmployee(parseYesNo(employee));
                    permission.setAdmin(parseYesNo(admin));
                    
                    currentPermissionDescription.addUserTypePermission(permission);
                    logger.debug("Thêm UserTypePermission: {} cho PermissionDescription", userType);
                }
            }

            // Lưu resource cuối cùng
            if (currentResource != null) {
                resources.add(currentResource);
            }

            workbook.close();
            logger.info("Đã đọc {} Resources từ file Excel", resources.size());

        } catch (IOException e) {
            logger.error("Lỗi khi đọc file Excel: {}", filePath, e);
            throw new RuntimeException("Không thể đọc file Excel: " + filePath, e);
        }

        return resources;
    }

    /**
     * Parse giá trị Yes/No thành Boolean
     * 
     * @param value giá trị string
     * @return true nếu là "Yes", false nếu là "No" hoặc rỗng, null nếu không xác định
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
