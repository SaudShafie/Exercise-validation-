package org.example.ExValidation.Controller;

import org.example.ExValidation.ApiResponse.ApiResponse;
import org.example.ExValidation.Model.Project;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/Q2")
public class ProjectTrackerController {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add-project")
    public ResponseEntity<?> addProject(@RequestBody @Validated Project project, Errors error) {
        if (error.hasErrors()) {
            return ResponseEntity.status(400).body(error.getFieldError().getDefaultMessage());
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("New Project has been Added"));
    }

    @GetMapping("/display-projects")
    public ResponseEntity<?> displayProjects() {
        if (projects.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There is no projects in the tracker"));

        }
        return ResponseEntity.status(200).body(projects);
    }

    @PutMapping("/update-project/{id}")
    public ResponseEntity<?> updateProject(@PathVariable String id, @RequestBody @Validated Project project, Errors error) {
        if (error.hasErrors()) {
            return ResponseEntity.status(400).body(error.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equalsIgnoreCase(id)) {
                projects.set(i, project);
                return ResponseEntity.status(200).body(new ApiResponse("project has been updated"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No project with such ID"));

    }

    @DeleteMapping("/delete-project/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equalsIgnoreCase(id)) {
                projects.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("project has been deleted"));

            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No project with such ID"));

    }

    @PutMapping("/change-status/{id}/{status}")
    public ResponseEntity<?> changeStatus(@PathVariable String id, @PathVariable String status) {
        if (!(status.equalsIgnoreCase("not started") || status.equalsIgnoreCase("completed") || status.equalsIgnoreCase("in progress"))) {
            return ResponseEntity.status(400).body(new ApiResponse("status should be one of { not started, in progress, completed }"));
        }


            for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equalsIgnoreCase(id)) {
                if (projects.get(i).getStatus().equals("completed")){
                    return ResponseEntity.status(400).body(new ApiResponse("a completed project status can not be change"));
                }
                if (projects.get(i).getStatus().equalsIgnoreCase("in progress")&&(status.equalsIgnoreCase("not started"))){
                    return ResponseEntity.status(400).body(new ApiResponse("an in progress project can not be "+status));
                }
                projects.get(i).setStatus(status);

                return ResponseEntity.status(200).body(new ApiResponse("Status has been changed to " + projects.get(i).getStatus()));


            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No project with such ID"));

    }

    @GetMapping("/search-by-title/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable @Validated String title) {

        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(projects.get(i));


            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No project with this title"));

    }

    @GetMapping("/search-by-company-name/{companyName}")
    public ResponseEntity<?> searchByCompanyName(@PathVariable String companyName) {
        ArrayList<Project> projects1 = new ArrayList<>();
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getCompanyName().equalsIgnoreCase(companyName)) {
                projects1.add(projects.get(i));


            }
        }
        if (projects1.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no project under "+companyName+" company name"));

        }
        return ResponseEntity.status(200).body(projects1);

    }


}
