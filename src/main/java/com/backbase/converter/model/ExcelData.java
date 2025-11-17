package com.backbase.converter.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Model đại diện cho một hàng dữ liệu từ file Excel
 */
public class ExcelData {
    private Map<String, String> data;

    public ExcelData() {
        this.data = new HashMap<>();
    }

    public void put(String key, String value) {
        this.data.put(key, value);
    }

    public String get(String key) {
        return this.data.get(key);
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public void setData(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "ExcelData{" +
                "data=" + data +
                '}';
    }
}
