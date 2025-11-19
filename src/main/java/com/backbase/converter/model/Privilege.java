package com.backbase.converter.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing Privilege (grandchild of Resource, child of Business Function)
 * Each Privilege can have multiple PermissionDescriptions
 * Each PermissionDescription can have multiple UserTypePermissions
 */
public class Privilege {
    private String privilegeName;
    private List<PermissionDescription> permissionDescriptions;

    public Privilege() {
        this.permissionDescriptions = new ArrayList<>();
    }

    public Privilege(String privilegeName) {
        this.privilegeName = privilegeName;
        this.permissionDescriptions = new ArrayList<>();
    }

    public String getPrivilegeName() {
        return privilegeName;
    }

    public void setPrivilegeName(String privilegeName) {
        this.privilegeName = privilegeName;
    }

    public List<PermissionDescription> getPermissionDescriptions() {
        return permissionDescriptions;
    }

    public void setPermissionDescriptions(List<PermissionDescription> permissionDescriptions) {
        this.permissionDescriptions = permissionDescriptions;
    }

    public void addPermissionDescription(PermissionDescription permissionDescription) {
        this.permissionDescriptions.add(permissionDescription);
    }

    @Override
    public String toString() {
        return "Privilege{" +
                "privilegeName='" + privilegeName + '\'' +
                ", permissionDescriptions=" + permissionDescriptions +
                '}';
    }
}
