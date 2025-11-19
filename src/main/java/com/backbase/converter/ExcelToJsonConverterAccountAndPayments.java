package com.backbase.converter;

import com.backbase.converter.model.Resource;
import com.backbase.converter.model.UserTypePermission;
import com.backbase.converter.model.json.UserTypeTemplate;
import com.backbase.converter.reader.ExcelReader;
import com.backbase.converter.reader.ExcelReaderAccountAndPayments;
import com.backbase.converter.transformer.ExcelToJsonTransformer;
import com.backbase.converter.transformer.ExcelToJsonTransformerAccountAndPayments;
import com.backbase.converter.writer.JsonWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main class - Excel to JSON conversion tool
 */
public class ExcelToJsonConverterAccountAndPayments {
    private static final Logger logger = LoggerFactory.getLogger(ExcelToJsonConverterAccountAndPayments.class);

    private ExcelToJsonTransformerAccountAndPayments transformer;
    private JsonWriter jsonWriter;

    public ExcelToJsonConverterAccountAndPayments() {
        this.transformer = new ExcelToJsonTransformerAccountAndPayments();
        this.jsonWriter = new JsonWriter(true);
    }

    public static void main(String[] args) {
        logger.info("Excel to JSON Converter");

        ExcelToJsonConverterAccountAndPayments converter = new ExcelToJsonConverterAccountAndPayments();

        try {
            // Determine input and output file paths
            String inputFilePath;
            String outputFilePath;
            
            if (args.length >= 2) {
                // Method 1: Use command-line arguments
                inputFilePath = args[0];
                outputFilePath = args[1];
                logger.info("Using command-line arguments");
                logger.info("Input file: {}", inputFilePath);
                logger.info("Output file: {}", outputFilePath);
            } else if (args.length == 1) {
                // Single argument provided - use it as input, auto-generate output name
                inputFilePath = args[0];
                outputFilePath = generateOutputFileName(inputFilePath);
                logger.info("Input file: {}", inputFilePath);
                logger.info("Output file: {}", outputFilePath);
            } else {
                // Method 2: Auto-detect Excel file in current directory
                inputFilePath = findExcelFileInCurrentDirectory();
                outputFilePath = generateOutputFileName(inputFilePath);
                logger.info("Auto-detected Excel file in current directory");
                logger.info("Input file: {}", inputFilePath);
                logger.info("Output file: {}", outputFilePath);
            }
            
            logger.info("========== Reading Resources from Identity Management ==========");
            
            ExcelReaderAccountAndPayments reader = new ExcelReaderAccountAndPayments();
            List<Resource> resources = reader.readResourcesFromIdentityManagement(inputFilePath);

            // Get all UserTypePermissions from resources
            List<UserTypePermission> allPermissions = resources.stream()
                    .flatMap(resource -> resource.getBusinessFunctions().stream())
                    .flatMap(bf -> bf.getPrivileges().stream())
                    .flatMap(privilege -> privilege.getPermissionDescriptions().stream())
                    .flatMap(pd -> pd.getUserTypePermissions().stream())
                    .collect(Collectors.toList());

            logger.info("Found {} UserTypePermissions", allPermissions.size());
            
            // Transform to template format
            List<UserTypeTemplate> templates = converter.transformer.transformToUserTypeTemplate(allPermissions);
            
            // Write to JSON file
            converter.jsonWriter.writeJson(templates, outputFilePath);
            logger.info("Successfully wrote templates to file: {}", outputFilePath);
            
        } catch (Exception e) {
            logger.error("Error when processing Excel to JSON conversion: {}", e.getMessage(), e);
            System.exit(1);
        }
    }
    
    /**
     * Find the first Excel file (.xlsx or .xls) in the current directory
     * 
     * @return path to Excel file
     * @throws RuntimeException if no Excel file found
     */
    private static String findExcelFileInCurrentDirectory() {
        File currentDir = new File(".");
        File[] files = currentDir.listFiles((dir, name) -> 
            name.toLowerCase().endsWith(".xlsx") || name.toLowerCase().endsWith(".xls")
        );
        
        if (files == null || files.length == 0) {
            throw new RuntimeException("No Excel file (.xlsx or .xls) found in current directory");
        }
        
        if (files.length > 1) {
            logger.warn("Multiple Excel files found. Using: {}", files[0].getName());
        }
        
        return files[0].getPath();
    }
    
    /**
     * Generate output JSON file name based on input file name
     * 
     * @param inputFilePath input Excel file path
     * @return output JSON file path
     */
    private static String generateOutputFileName(String inputFilePath) {
        File inputFile = new File(inputFilePath);
        String parentDir = inputFile.getParent();
        String fileName = inputFile.getName();
        
        // Remove file extension and add .json
        String nameWithoutExt = fileName.replaceFirst("[.][^.]+$", "");
        String outputFileName = nameWithoutExt + ".json";
        
        // If input has parent directory, use same directory for output
        if (parentDir != null) {
            return new File(parentDir, outputFileName).getPath();
        } else {
            return outputFileName;
        }
    }
}
