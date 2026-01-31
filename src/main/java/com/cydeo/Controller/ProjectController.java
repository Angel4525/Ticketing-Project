package com.cydeo.Controller;

import com.cydeo.dto.ProjectDTO;
import com.cydeo.dto.ResponseWrapper;
import com.cydeo.dto.UserDTO;
import com.cydeo.service.ProjectService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    //return all projects
    @GetMapping
    public ResponseEntity<ResponseWrapper> getProjects() {

        List<ProjectDTO> projectList = projectService.listAllProjects();

        return ResponseEntity.ok(new ResponseWrapper("Projects are successfully retrieved", projectList));
    }

    //retrieve a specific project
    @GetMapping("/{code}")
    public ResponseEntity<ResponseWrapper> getProjectByCode(@PathVariable("code") String code) {

        ProjectDTO projectDTO = projectService.getByProjectCode(code);

        return ResponseEntity.ok(new ResponseWrapper("Project is successfully retrieved", projectDTO));
    }

    //creating a project
    @PostMapping
    public ResponseEntity<ResponseWrapper> createProject(@RequestBody ProjectDTO projectDTO) {

        projectService.save(projectDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper("Project is successfully created", 201));
    }

    //updating a project
    @PutMapping("{projectCode}")
    public ResponseEntity<ResponseWrapper> updateProject(@PathVariable("projectCode") String projectCode, @RequestBody ProjectDTO project) {

        projectService.update(projectCode, project);

        return ResponseEntity.ok(new ResponseWrapper("Project is updated"));
    }
    @DeleteMapping("/{projectCode}")
    public ResponseEntity<ResponseWrapper> deleteProject(@PathVariable("projectCode") String projectCode){

        projectService.delete((projectCode));

        return ResponseEntity.ok(new ResponseWrapper("project is deleted"));
    }

    @GetMapping("/manager/project-status")
    public ResponseEntity<ResponseWrapper> getProjectByManager(){

       List<ProjectDTO> projectDTOList= projectService.listAllProjectDetails();

       return ResponseEntity.ok(new ResponseWrapper("Projects successfully retrieved", projectDTOList));
    }

    //completing a project
    @PutMapping("manager/complete/{projectCode}")
    public ResponseEntity<ResponseWrapper> managerCompleteProject(@PathVariable("projectCode") String projectCode){

        projectService.complete(projectCode);

        return ResponseEntity.ok(new ResponseWrapper("Projects successfully completed"));

    }

}
