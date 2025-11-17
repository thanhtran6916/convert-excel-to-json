# Excel to JSON Converter

Tool Java để chuyển đổi dữ liệu từ file Excel thành file JSON theo template đã cho.

## Tính năng

- ✅ Đọc dữ liệu từ file Excel (.xlsx, .xls)
- ✅ Chuyển đổi sang JSON với template tuỳ chỉnh
- ✅ Hỗ trợ mapping cột sang field JSON
- ✅ Ghi dữ liệu JSON vào file
- ✅ Hỗ trợ nhiều sheets trong Excel
- ✅ Logging chi tiết
- ✅ Xử lý lỗi toàn diện

## Cấu trúc Project

```
src/
├── main/
│   ├── java/
│   │   └── com/backbase/converter/
│   │       ├── ExcelToJsonConverter.java     # Main class
│   │       ├── model/
│   │       │   ├── CsvData.java              # Model dữ liệu
│   │       │   └── JsonTemplate.java         # Model template JSON
│   │       ├── reader/
│   │       │   └── ExcelReader.java          # Đọc file Excel
│   │       ├── transformer/
│   │       │   └── CsvToJsonTransformer.java # Chuyển đổi -> JSON
│   │       └── writer/
│   │           └── JsonWriter.java           # Ghi file JSON
│   └── resources/
│       └── logback.xml                       # Cấu hình logging
└── test/                                     # Test cases
```

## Cách sử dụng

### 1. Chuyển đổi Excel đơn giản (không cần template)

```java
ExcelToJsonConverter converter = new ExcelToJsonConverter();
converter.convertExcelSimple(
    "input/data.xlsx",
    "output/data.json"
);
```

### 2. Chuyển đổi Excel với template

```java
// Tạo template
JsonTemplate template = new JsonTemplate();
template.put("id", "");
template.put("name", "");
template.put("email", "");
template.put("status", "active");

// Tạo mapping config
Map<String, String> mappingConfig = new HashMap<>();
mappingConfig.put("user_id", "id");          // Excel column -> JSON field
mappingConfig.put("full_name", "name");
mappingConfig.put("email_address", "email");

// Chuyển đổi
converter.convertWithTemplate(
    "input/users.xlsx",
    "output/users.json",
    template,
    mappingConfig
);
```

### 3. Chuyển đổi Excel từ sheet cụ thể

```java
// Chuyển đổi từ sheet thứ 2 (index = 1)
converter.convertWithTemplate(
    "input/data.xlsx",
    "output/data.json",
    template,
    mappingConfig,
    1  // Sheet index
);
```

## Build & Run

### Build project
```bash
mvn clean install
```

### Run main class
```bash
mvn exec:java -Dexec.mainClass="com.backbase.converter.CsvToJsonConverter"
```

### Run tests
```bash
mvn test
```

## Dependencies

- **Gson** - Xử lý JSON
- **Apache POI** - Đọc file Excel (.xlsx, .xls)
- **SLF4J + Logback** - Logging
- **JUnit** - Unit testing

### Output Example

### Input Excel (users.xlsx)
```
user_id | full_name    | email_address         | phone_number
1       | Nguyễn Văn A | nguyena@example.com   | 0901234567
2       | Trần Thị B   | tranb@example.com     | 0902345678
```

### Output JSON
```json
[
  {
    "userId": "1",
    "userName": "Nguyễn Văn A",
    "userEmail": "nguyena@example.com",
    "userPhone": "0901234567",
    "status": "active"
  },
  {
    "userId": "2",
    "userName": "Trần Thị B",
    "userEmail": "tranb@example.com",
    "userPhone": "0902345678",
    "status": "active"
  }
]
```

## Tác giả

Created for Backbase

## License

MIT License
