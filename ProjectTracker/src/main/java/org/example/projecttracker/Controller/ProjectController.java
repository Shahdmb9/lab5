package org.example.projecttracker.Controller;


import org.example.projecttracker.ApiResponse.ApiResponse;
import org.example.projecttracker.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects=new ArrayList<>();

    @PostMapping("/addProject")
    public ApiResponse addProject(@RequestBody Project project) {
        projects.add(project);
        return new ApiResponse("project added successfully");
    }

    @GetMapping("/getAllProject")
    public ArrayList<Project> getProjects() {
        return projects;
    }

    @PutMapping("/updateProject/{id}")
    public ApiResponse updateProject(@PathVariable String id,@RequestBody Project project) {
        for (int i = 0; i < projects.size(); i++) {
            if(projects.get(i).getId().equals(id)) {
                projects.set(i, project);
                return new ApiResponse("project with id "+id+" updated successfully");
            }
        }
        return new ApiResponse("project not found");
    }

    @DeleteMapping("/deleteProject/{id}")
    public ApiResponse deleteProject(@PathVariable String id) {
        for(Project project:projects) {
            if(project.getId().equals(id)) {
                projects.remove(project);
                return new ApiResponse("project with id "+id+" deleted successfully");
            }
        }
        return new ApiResponse("project not found");
    }

    @PutMapping("/updateProjectStatus/{id}")
    public ApiResponse projectStatus(@PathVariable String id) {
        for(Project project:projects) {
            if(project.getId().equals(id)) {
                project.setStatus(!project.isStatus());
                return new ApiResponse("project with id "+id+" status updated successfully to "+project.isStatus());
            }
        }
        return new ApiResponse("project not found");
    }

    @GetMapping("/getProjectByTitle/{title}")
    public Project getProjectByTitle(@PathVariable String title){
        for (Project project:projects) {
            if(project.getTitle().equalsIgnoreCase(title)) {
                return project;
            }
        }
        return null;
    }

    @GetMapping("/getProjectsByCompany/{companyName}")
    public ArrayList<Project> getProjectsByCompany(@PathVariable String companyName){
        ArrayList<Project> projectsByCompany=new ArrayList<>();
        for(Project project:projects) {
            if(project.getCompanyName().equalsIgnoreCase(companyName)) {
                projectsByCompany.add(project);
            }
        }
        return projectsByCompany;
    }

}
