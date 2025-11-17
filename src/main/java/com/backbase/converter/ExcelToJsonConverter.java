package com.backbase.converter;

import com.backbase.converter.model.ExcelData;
import com.backbase.converter.model.JsonTemplate;
import com.backbase.converter.model.Resource;
import com.backbase.converter.model.BusinessFunction;
import com.backbase.converter.model.Privilege;
import com.backbase.converter.model.PermissionDescription;
import com.backbase.converter.model.UserTypePermission;
import com.backbase.converter.reader.ExcelReader;
import com.backbase.converter.transformer.ExcelToJsonTransformer;
import com.backbase.converter.writer.JsonWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * Main class - Tool chuyển đổi Excel sang JSON
 */
public class ExcelToJsonConverter {
    private static final Logger logger = LoggerFactory.getLogger(ExcelToJsonConverter.class);

    private ExcelReader excelReader;
    private ExcelToJsonTransformer transformer;
    private JsonWriter jsonWriter;

    public ExcelToJsonConverter() {
        this.excelReader = new ExcelReader();
        this.transformer = new ExcelToJsonTransformer();
        this.jsonWriter = new JsonWriter(true);
    }

    /**
     * Chuyển đổi Excel sang JSON với template
     */
    public void convertExcelWithTemplate(String excelFilePath, 
                                        String jsonOutputPath, 
                                        JsonTemplate template, 
                                        Map<String, String> mappingConfig) {
        logger.info("=== Bắt đầu chuyển đổi Excel sang JSON với template ===");
        
        // Bước 1: Đọc dữ liệu Excel
        List<ExcelData> excelDataList = excelReader.readExcel(excelFilePath);
        
        // Bước 2: Chuyển đổi sang JSON
        List<Map<String, Object>> jsonList = transformer.transform(excelDataList, template, mappingConfig);
        
        // Bước 3: Ghi JSON vào file
        jsonWriter.writeJsonArray(jsonList, jsonOutputPath);
        
        logger.info("=== Chuyển đổi hoàn tất ===");
    }

    /**
     * Chuyển đổi Excel sang JSON mà không cần template
     */
    public void convertExcelSimple(String excelFilePath, String jsonOutputPath) {
        logger.info("=== Bắt đầu chuyển đổi Excel sang JSON (đơn giản) ===");
        
        // Bước 1: Đọc dữ liệu Excel
        List<ExcelData> excelDataList = excelReader.readExcel(excelFilePath);
        
        // Bước 2: Chuyển đổi sang JSON (đơn giản)
        List<Map<String, Object>> jsonList = transformer.transformSimple(excelDataList);
        
        // Bước 3: Ghi JSON vào file
        jsonWriter.writeJsonArray(jsonList, jsonOutputPath);
        
        logger.info("=== Chuyển đổi hoàn tất ===");
    }

    /**
     * Chuyển đổi Excel sang JSON với template (sử dụng sheet đầu tiên)
     */
    public void convertWithTemplate(String excelFilePath,
                                    String jsonOutputPath,
                                    JsonTemplate template,
                                    Map<String, String> mappingConfig) {
        convertWithTemplate(excelFilePath, jsonOutputPath, template, mappingConfig, 0);
    }

    /**
     * Chuyển đổi Excel sang JSON với sheet cụ thể
     */
    public void convertWithTemplate(String excelFilePath,
                                    String jsonOutputPath,
                                    JsonTemplate template,
                                    Map<String, String> mappingConfig,
                                    int sheetIndex) {
        logger.info("=== Bắt đầu chuyển đổi Excel sang JSON (Sheet {}) ===", sheetIndex);
        
        List<ExcelData> excelDataList = excelReader.readExcel(excelFilePath, true, sheetIndex);
        List<Map<String, Object>> jsonList = transformer.transform(excelDataList, template, mappingConfig);
        jsonWriter.writeJsonArray(jsonList, jsonOutputPath);
        
        logger.info("=== Chuyển đổi hoàn tất ===");
    }

    public static void main(String[] args) {
        logger.info("Excel to JSON Converter - v1.0");

        ExcelToJsonConverter converter = new ExcelToJsonConverter();

        // ========== Đọc Resources từ Identity Management sheet ==========
        try {
            logger.info("\n========== EXAMPLE 3: Đọc Resources từ Identity Management ==========");
            
            ExcelReader reader = new ExcelReader();
            List<Resource> resources = reader.readResourcesFromIdentityManagement(
                    "src/main/resources/template_reviewed_11.11.25 (1).xlsx"
            );
            
            // In ra kết quả
            logger.info("Tìm thấy {} Resources", resources.size());
            for (Resource resource : resources) {
                logger.info("Resource: {}", resource.getResourceName());
                for (BusinessFunction bf : resource.getBusinessFunctions()) {
                    logger.info("  - Business Function: {} (ID: {})", 
                            bf.getBusinessFunctionName(), bf.getFunctionId());
                    for (Privilege priv : bf.getPrivileges()) {
                        logger.info("    + Privilege: {}", priv.getPrivilegeName());
                        for (PermissionDescription permDesc : priv.getPermissionDescriptions()) {
                            logger.info("      > Description: {}", permDesc.getDescription());
                            for (UserTypePermission utp : permDesc.getUserTypePermissions()) {
                                logger.info("        * UserType: {} - ViewOnly: {}, Input: {}, Authorise: {}, Employee: {}, Admin: {}", 
                                        utp.getUserType(),
                                        utp.getViewOnly(),
                                        utp.getInput(),
                                        utp.getAuthorise(),
                                        utp.getEmployee(),
                                        utp.getAdmin());
                            }
                        }
                    }
                }
            }
            
            // Ghi ra file JSON
            converter.jsonWriter.writeJson(resources, "output/template_reviewed_11.11.25.json");
            logger.info("Đã ghi Resources vào file: output/template_reviewed_11.11.25.json");
            
        } catch (Exception e) {
            logger.error("Lỗi trong Example 3: {}", e.getMessage(), e);
        }
    }
}
