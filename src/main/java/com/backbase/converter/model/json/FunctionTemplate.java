package com.backbase.converter.model.json;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing Function in JSON template
 */
public class FunctionTemplate {
    private String name;
    private String functionId;
    private List<PrivilegeTemplate> privileges;

    public FunctionTemplate() {
        this.privileges = new ArrayList<>();
    }

    public FunctionTemplate(String name, String functionId) {
        this.name = name;
        this.functionId = functionId;
        this.privileges = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFunctionId() {
        return functionId;
    }

    public void setFunctionId(String functionId) {
        this.functionId = functionId;
    }

    public List<PrivilegeTemplate> getPrivileges() {
        return privileges;
    }

    public void setPrivileges(List<PrivilegeTemplate> privileges) {
        this.privileges = privileges;
    }

    public void addPrivilege(PrivilegeTemplate privilege) {
        this.privileges.add(privilege);
    }
}
