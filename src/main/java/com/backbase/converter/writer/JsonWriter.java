package com.backbase.converter.writer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Class để ghi dữ liệu JSON vào file
 */
public class JsonWriter {
    private static final Logger logger = LoggerFactory.getLogger(JsonWriter.class);
    private final Gson gson;

    public JsonWriter() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public JsonWriter(boolean prettyPrint) {
        if (prettyPrint) {
            this.gson = new GsonBuilder().setPrettyPrinting().create();
        } else {
            this.gson = new Gson();
        }
    }

    /**
     * Ghi danh sách JSON objects vào file
     */
    public void writeJsonArray(List<Map<String, Object>> jsonList, String outputFilePath) {
        try {
            // Tạo folder nếu chưa tồn tại
            File outputFile = new File(outputFilePath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            try (FileWriter writer = new FileWriter(outputFilePath)) {
                String jsonString = gson.toJson(jsonList);
                writer.write(jsonString);
                logger.info("Đã ghi {} JSON objects vào file: {}", jsonList.size(), outputFilePath);
            }
        } catch (IOException e) {
            logger.error("Lỗi khi ghi file JSON: {}", outputFilePath, e);
            throw new RuntimeException("Không thể ghi file JSON: " + outputFilePath, e);
        }
    }

    /**
     * Ghi một JSON object vào file
     *
     * @param jsonObject Map đại diện cho JSON object
     * @param outputFilePath đường dẫn file output
     */
    public void writeJsonObject(Map<String, Object> jsonObject, String outputFilePath) {
        try (FileWriter writer = new FileWriter(outputFilePath)) {
            String jsonString = gson.toJson(jsonObject);
            writer.write(jsonString);
            logger.info("Đã ghi JSON object vào file: {}", outputFilePath);
        } catch (IOException e) {
            logger.error("Lỗi khi ghi file JSON: {}", outputFilePath, e);
            throw new RuntimeException("Không thể ghi file JSON: " + outputFilePath, e);
        }
    }

    /**
     * Ghi bất kỳ object nào vào file JSON (generic method)
     *
     * @param object Object cần ghi (có thể là List, Map, POJO, etc.)
     * @param outputFilePath đường dẫn file output
     */
    public void writeJson(Object object, String outputFilePath) {
        try {
            // Tạo folder nếu chưa tồn tại
            File outputFile = new File(outputFilePath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            try (FileWriter writer = new FileWriter(outputFilePath)) {
                String jsonString = gson.toJson(object);
                writer.write(jsonString);
                logger.info("Đã ghi object vào file: {}", outputFilePath);
            }
        } catch (IOException e) {
            logger.error("Lỗi khi ghi file JSON: {}", outputFilePath, e);
            throw new RuntimeException("Không thể ghi file JSON: " + outputFilePath, e);
        }
    }
}
