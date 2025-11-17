package com.backbase.converter.transformer;

import com.backbase.converter.model.ExcelData;
import com.backbase.converter.model.JsonTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class để chuyển đổi dữ liệu Excel sang JSON theo template
 */
public class ExcelToJsonTransformer {
    private static final Logger logger = LoggerFactory.getLogger(ExcelToJsonTransformer.class);

    /**
     * Chuyển đổi danh sách ExcelData sang danh sách JSON object theo template
     */
    public List<Map<String, Object>> transform(List<ExcelData> excelDataList, 
                                               JsonTemplate template, 
                                               Map<String, String> mappingConfig) {
        List<Map<String, Object>> jsonList = new ArrayList<>();

        logger.info("Bắt đầu chuyển đổi {} hàng Excel sang JSON", excelDataList.size());

        for (ExcelData excelData : excelDataList) {
            Map<String, Object> jsonObject = transformSingleRow(excelData, template, mappingConfig);
            jsonList.add(jsonObject);
        }

        logger.info("Đã chuyển đổi hoàn tất");
        return jsonList;
    }

    /**
     * Chuyển đổi một hàng Excel sang JSON object
     */
    private Map<String, Object> transformSingleRow(ExcelData excelData, 
                                                    JsonTemplate template, 
                                                    Map<String, String> mappingConfig) {
        Map<String, Object> jsonObject = new HashMap<>(template.getTemplate());

        // Ánh xạ dữ liệu Excel vào JSON template
        for (Map.Entry<String, String> mapping : mappingConfig.entrySet()) {
            String excelColumn = mapping.getKey();      // column từ Excel
            String jsonField = mapping.getValue();      // field trong JSON
            
            String value = excelData.get(excelColumn);
            
            if (value != null && !value.trim().isEmpty()) {
                jsonObject.put(jsonField, value);
            }
        }

        return jsonObject;
    }

    /**
     * Chuyển đổi dữ liệu Excel sang JSON mà không cần template
     */
    public List<Map<String, Object>> transformSimple(List<ExcelData> excelDataList) {
        List<Map<String, Object>> jsonList = new ArrayList<>();

        logger.info("Bắt đầu chuyển đổi đơn giản {} hàng Excel sang JSON", excelDataList.size());

        for (ExcelData excelData : excelDataList) {
            Map<String, Object> jsonObject = new HashMap<>(excelData.getData());
            jsonList.add(jsonObject);
        }

        logger.info("Đã chuyển đổi hoàn tất");
        return jsonList;
    }
}
