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
 * Class for writing JSON data to file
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
     * Write list of JSON objects to file
     */
    public void writeJsonArray(List<Map<String, Object>> jsonList, String outputFilePath) {
        try {
            // Create folder if not exists
            File outputFile = new File(outputFilePath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            try (FileWriter writer = new FileWriter(outputFilePath)) {
                String jsonString = gson.toJson(jsonList);
                writer.write(jsonString);
                logger.info("Successfully wrote {} JSON objects to file: {}", jsonList.size(), outputFilePath);
            }
        } catch (IOException e) {
            logger.error("Lỗi khi ghi file JSON: {}", outputFilePath, e);
            throw new RuntimeException("Không thể ghi file JSON: " + outputFilePath, e);
        }
    }

    /**
     * Write a JSON object to file
     *
     * @param jsonObject Map representing JSON object
     * @param outputFilePath output file path
     */
    public void writeJsonObject(Map<String, Object> jsonObject, String outputFilePath) {
        try (FileWriter writer = new FileWriter(outputFilePath)) {
            String jsonString = gson.toJson(jsonObject);
            writer.write(jsonString);
            logger.info("Successfully wrote JSON object to file: {}", outputFilePath);
        } catch (IOException e) {
            logger.error("Error writing JSON file: {}", outputFilePath, e);
            throw new RuntimeException("Cannot write JSON file: " + outputFilePath, e);
        }
    }

    /**
     * Write any object to JSON file (generic method)
     *
     * @param object Object to write (can be List, Map, POJO, etc.)
     * @param outputFilePath output file path
     */
    public void writeJson(Object object, String outputFilePath) {
        try {
            // Create folder if not exists
            File outputFile = new File(outputFilePath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            try (FileWriter writer = new FileWriter(outputFilePath)) {
                String jsonString = gson.toJson(object);
                writer.write(jsonString);
                logger.info("Successfully wrote object to file: {}", outputFilePath);
            }
        } catch (IOException e) {
            logger.error("Error writing JSON file: {}", outputFilePath, e);
            throw new RuntimeException("Cannot write JSON file: " + outputFilePath, e);
        }
    }
}
