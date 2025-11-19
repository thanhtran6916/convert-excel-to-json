package com.backbase.converter.model;

/**
 * Model representing permissions for a specific User Type
 */
public class UserTypePermission {
    private String userType;
    private Boolean viewOnly;
    private Boolean input;
    private Boolean authorise;
    private Boolean employee;
    private Boolean admin;
    private String businessFunctionName;
    private String functionId;
    private String privilegeName;

    public UserTypePermission() {
    }

    public UserTypePermission(String userType) {
        this.userType = userType;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public Boolean getViewOnly() {
        return viewOnly;
    }

    public void setViewOnly(Boolean viewOnly) {
        this.viewOnly = viewOnly;
    }

    public Boolean getInput() {
        return input;
    }

    public void setInput(Boolean input) {
        this.input = input;
    }

    public Boolean getAuthorise() {
        return authorise;
    }

    public void setAuthorise(Boolean authorise) {
        this.authorise = authorise;
    }

    public Boolean getEmployee() {
        return employee;
    }

    public void setEmployee(Boolean employee) {
        this.employee = employee;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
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

    public String getPrivilegeName() {
        return privilegeName;
    }

    public void setPrivilegeName(String privilegeName) {
        this.privilegeName = privilegeName;
    }

    @Override
    public String toString() {
        return "UserTypePermission{" +
                "userType='" + userType + '\'' +
                ", viewOnly=" + viewOnly +
                ", input=" + input +
                ", authorise=" + authorise +
                ", employee=" + employee +
                ", admin=" + admin +
                '}';
    }
}
