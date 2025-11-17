package com.backbase.converter.model;

/**
 * Model đại diện cho quyền của một User Type cụ thể
 */
public class UserTypePermission {
    private String userType;
    private Boolean viewOnly;
    private Boolean input;
    private Boolean authorise;
    private Boolean employee;
    private Boolean admin;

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
