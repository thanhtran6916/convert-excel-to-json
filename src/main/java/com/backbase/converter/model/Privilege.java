package com.backbase.converter.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model đại diện cho Privilege (cháu của Resource, con của Business Function)
 * Mỗi Privilege có thể có nhiều PermissionDescription
 * Mỗi PermissionDescription có thể có nhiều UserTypePermission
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
