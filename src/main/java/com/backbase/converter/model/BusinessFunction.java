package com.backbase.converter.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing Business Function (child of Resource)
 */
public class BusinessFunction {
    private String businessFunctionName;
    private String functionId;
    private List<Privilege> privileges;

    public BusinessFunction() {
        this.privileges = new ArrayList<>();
    }

    public BusinessFunction(String businessFunctionName, String functionId) {
        this.businessFunctionName = businessFunctionName;
        this.functionId = functionId;
        this.privileges = new ArrayList<>();
    }

    public String getBusinessFunctionName() {
        return businessFunctionName;
    }

    public void setBusinessFunctionName(String businessFunctionName) {
        this.businessFunctionName = businessFunctionName;
    }

    public String getFunctionId() {
        return functionId;
    }

    public void setFunctionId(String functionId) {
        this.functionId = functionId;
    }

    public List<Privilege> getPrivileges() {
        return privileges;
    }

    public void setPrivileges(List<Privilege> privileges) {
        this.privileges = privileges;
    }

    public void addPrivilege(Privilege privilege) {
        this.privileges.add(privilege);
    }

    @Override
    public String toString() {
        return "BusinessFunction{" +
                "businessFunctionName='" + businessFunctionName + '\'' +
                ", functionId='" + functionId + '\'' +
                ", privileges=" + privileges +
                '}';
    }
}
