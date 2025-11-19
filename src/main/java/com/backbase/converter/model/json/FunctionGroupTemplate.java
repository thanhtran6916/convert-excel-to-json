package com.backbase.converter.model.json;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing Function Group in JSON template
 */
public class FunctionGroupTemplate {
    private String name;
    private String type;
    private List<FunctionTemplate> functions;

    public FunctionGroupTemplate() {
        this.type = "TEMPLATE";
        this.functions = new ArrayList<>();
    }

    public FunctionGroupTemplate(String name) {
        this.name = name;
        this.type = "TEMPLATE";
        this.functions = new ArrayList<>();
    }

    public FunctionGroupTemplate(String name, String type) {
        this.name = name.toUpperCase();
        this.type = type;
        this.functions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<FunctionTemplate> getFunctions() {
        return functions;
    }

    public void setFunctions(List<FunctionTemplate> functions) {
        this.functions = functions;
    }

    public void addFunction(FunctionTemplate function) {
        this.functions.add(function);
    }
}
