package com.backbase.converter.transformer;

import com.backbase.converter.model.UserTypePermission;
import com.backbase.converter.model.json.FunctionGroupTemplate;
import com.backbase.converter.model.json.FunctionTemplate;
import com.backbase.converter.model.json.PrivilegeTemplate;
import com.backbase.converter.model.json.UserTypeTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Class for transforming Excel data to JSON according to template
 */
public class ExcelToJsonTransformerAccountAndPayments {
    private static final Logger logger = LoggerFactory.getLogger(ExcelToJsonTransformerAccountAndPayments.class);

    /**
     * Transform list of UserTypePermission to JSON template output
     * Creates 2 templates: Bank Admin and Bank Employee
     */
    public List<UserTypeTemplate> transformToUserTypeTemplate(List<UserTypePermission> permissions) {
        logger.info("Starting to transform {} UserTypePermission to template", permissions.size());

        List<UserTypeTemplate> templates = new ArrayList<>();

        // Create Inputter template
        UserTypeTemplate inputterTemplate = createUserTypeTemplate(
                "Inputter",
                "Inputter Access",
                permissions.stream()
                        .filter(p -> Boolean.TRUE.equals(p.getInput()))
                        .collect(Collectors.toList())
        );
        templates.add(inputterTemplate);

        // Create Authoriser template
        UserTypeTemplate authoriserTemplate = createUserTypeTemplate(
                "Authoriser",
                "Authoriser Access",
                permissions.stream()
                        .filter(p -> Boolean.TRUE.equals(p.getAuthorise()))
                        .collect(Collectors.toList())
        );
        templates.add(authoriserTemplate);

        // Create Viewonly template
        UserTypeTemplate viewonlyTemplate = createUserTypeTemplate(
                "Viewonly",
                "Viewonly Access",
                permissions.stream()
                        .filter(p -> Boolean.TRUE.equals(p.getViewOnly()))
                        .collect(Collectors.toList())
        );
        templates.add(viewonlyTemplate);

        // Create Superuser template
        UserTypeTemplate superuserTemplate = createUserTypeTemplate(
                "Superuser",
                "Superuser Access",
                permissions.stream()
                        .filter(p -> Boolean.TRUE.equals(p.getInput()) || Boolean.TRUE.equals(p.getAuthorise()))
                        .collect(Collectors.toList())
        );
        templates.add(superuserTemplate);

        logger.info("Successfully created {} templates", templates.size());
        return templates;
    }

    /**
     * Create a UserTypeTemplate from list of permissions
     */
    private UserTypeTemplate createUserTypeTemplate(String name, String description, List<UserTypePermission> permissions) {
        UserTypeTemplate template = new UserTypeTemplate(name, description);
        
        // Create function group
        FunctionGroupTemplate functionGroup = new FunctionGroupTemplate(name, "DEFAULT");
        
        // Group permissions by businessFunctionName and functionId
        Map<String, List<UserTypePermission>> groupedByFunction = permissions.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getBusinessFunctionName() + "_" + p.getFunctionId()
                ));

        // Create functions from groups
        for (Map.Entry<String, List<UserTypePermission>> entry : groupedByFunction.entrySet()) {
            List<UserTypePermission> perms = entry.getValue();
            if (!perms.isEmpty()) {
                UserTypePermission first = perms.get(0);
                
                // Create function
                FunctionTemplate function = new FunctionTemplate(
                        first.getBusinessFunctionName(),
                        first.getFunctionId()
                );
                
                // Add privileges (remove duplicates)
                perms.stream()
                        .map(UserTypePermission::getPrivilegeName)
                        .distinct()
                        .forEach(privilegeName -> {
                            if (privilegeName != null && !privilegeName.trim().isEmpty()) {
                                function.addPrivilege(new PrivilegeTemplate(privilegeName));
                            }
                        });
                
                functionGroup.addFunction(function);
            }
        }
        
        template.addFunctionGroup(functionGroup);
        return template;
    }
}
