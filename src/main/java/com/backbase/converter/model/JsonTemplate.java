package com.backbase.converter.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Model representing JSON template
 */
public class JsonTemplate {
    private Map<String, Object> template;

    public JsonTemplate() {
        this.template = new HashMap<>();
    }

    public void put(String key, Object value) {
        this.template.put(key, value);
    }

    public Object get(String key) {
        return this.template.get(key);
    }

    public Map<String, Object> getTemplate() {
        return this.template;
    }

    public void setTemplate(Map<String, Object> template) {
        this.template = template;
    }

    @Override
    public String toString() {
        return "JsonTemplate{" +
                "template=" + template +
                '}';
    }
}
