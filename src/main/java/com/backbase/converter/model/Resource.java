package com.backbase.converter.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model representing Resource (parent)
 */
public class Resource {
    private String resourceName;
    private List<BusinessFunction> businessFunctions;

    public Resource() {
        this.businessFunctions = new ArrayList<>();
    }

    public Resource(String resourceName) {
        this.resourceName = resourceName;
        this.businessFunctions = new ArrayList<>();
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public List<BusinessFunction> getBusinessFunctions() {
        return businessFunctions;
    }

    public void setBusinessFunctions(List<BusinessFunction> businessFunctions) {
        this.businessFunctions = businessFunctions;
    }

    public void addBusinessFunction(BusinessFunction businessFunction) {
        this.businessFunctions.add(businessFunction);
    }

    @Override
    public String toString() {
        return "Resource{" +
                "resourceName='" + resourceName + '\'' +
                ", businessFunctions=" + businessFunctions +
                '}';
    }
}
