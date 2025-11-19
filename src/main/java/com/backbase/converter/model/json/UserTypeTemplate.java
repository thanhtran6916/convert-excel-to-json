package com.backbase.converter.model.json;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing User Type in JSON template (Bank Admin / Bank Employee)
 */
public class UserTypeTemplate {
    private String name;
    private String description;
    private List<FunctionGroupTemplate> functionGroups;

    public UserTypeTemplate() {
        this.functionGroups = new ArrayList<>();
    }

    public UserTypeTemplate(String name, String description) {
        this.name = name;
        this.description = description;
        this.functionGroups = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<FunctionGroupTemplate> getFunctionGroups() {
        return functionGroups;
    }

    public void setFunctionGroups(List<FunctionGroupTemplate> functionGroups) {
        this.functionGroups = functionGroups;
    }

    public void addFunctionGroup(FunctionGroupTemplate functionGroup) {
        this.functionGroups.add(functionGroup);
    }
}
