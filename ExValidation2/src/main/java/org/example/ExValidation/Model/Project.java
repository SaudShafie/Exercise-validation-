package org.example.ExValidation.Model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {
    @NotNull
    @Size(min = 3,message = "Id should be more then 3 character")
    private String id;
    @NotNull
    @Size(min = 8,message = "title should be more then 8 character")
    private  String title;
    @NotNull
    @Size(min = 15,message = "description should be more then 15 character")
    private String description;
    @NotNull
    @Pattern(regexp = "^(not started|in progress|completed)$",message = "status should be one of { not started, in progress, completed }")
    private String status;
    @NotNull
    @Size(min = 6,message = "Company name should be more then 6 character")
    private  String companyName;


}
