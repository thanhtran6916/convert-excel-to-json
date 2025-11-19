# Excel to JSON Converter

A tool to convert Excel data to JSON template format.

## Build

```bash
mvn clean package
```

This will create the JAR file: `target/excel-converter.jar`

## Usage

### Method 1: Specify both input and output

```bash
java -jar target/excel-converter.jar input.xlsx output.json
```

Or with Maven:

```bash
mvn exec:java -Dexec.mainClass="com.backbase.converter.ExcelToJsonConverter" \
  -Dexec.args="'input.xlsx' 'output.json'"
```

### Method 2: Specify input only (auto-generate output in same folder)

```bash
java -jar target/excel-converter.jar input.xlsx
```

Output will automatically create `input.json` in the same directory as input.

### Method 3: Auto-detect (automatically find Excel file)

```bash
cd /path/to/folder
java -jar excel-converter.jar
```

The tool will automatically:
- Find the first `.xlsx` or `.xls` file in the current directory
- Create JSON file with the same name in the same directory

## Requirements

- Java 11+
- Maven 3.6+ (for building)
