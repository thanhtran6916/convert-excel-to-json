package com.backbase.converter.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model đại diện cho một mô tả quyền cụ thể
 * Một Privilege có thể có nhiều PermissionDescription
 * Mỗi PermissionDescription có description và danh sách UserTypePermission
 */
public class PermissionDescription {
    private String description;
    private List<UserTypePermission> userTypePermissions;

    public PermissionDescription() {
        this.userTypePermissions = new ArrayList<>();
    }

    public PermissionDescription(String description) {
        this.description = description;
        this.userTypePermissions = new ArrayList<>();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<UserTypePermission> getUserTypePermissions() {
        return userTypePermissions;
    }

    public void setUserTypePermissions(List<UserTypePermission> userTypePermissions) {
        this.userTypePermissions = userTypePermissions;
    }

    public void addUserTypePermission(UserTypePermission permission) {
        this.userTypePermissions.add(permission);
    }

    @Override
    public String toString() {
        return "PermissionDescription{" +
                "description='" + description + '\'' +
                ", userTypePermissions=" + userTypePermissions +
                '}';
    }
}
