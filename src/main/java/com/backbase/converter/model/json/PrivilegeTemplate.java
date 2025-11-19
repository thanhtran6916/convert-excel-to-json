package com.backbase.converter.model.json;

/**
 * Model representing Privilege in JSON template
 */
public class PrivilegeTemplate {
    private String privilege;

    public PrivilegeTemplate() {
    }

    public PrivilegeTemplate(String privilege) {
        this.privilege = privilege;
    }

    public String getPrivilege() {
        return privilege;
    }

    public void setPrivilege(String privilege) {
        this.privilege = privilege;
    }
}
