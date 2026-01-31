package com.cydeo.Controller;

import com.cydeo.dto.ResponseWrapper;
import com.cydeo.dto.TaskDTO;
import com.cydeo.enums.Status;
import com.cydeo.service.TaskService;
import org.apache.catalina.filters.AddDefaultCharsetFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping
    public ResponseEntity<ResponseWrapper> getTasks() {

        List<TaskDTO> taskDTOList = taskService.listAllTasks();

        return ResponseEntity.ok(new ResponseWrapper("Tasks are successfully retrieved", taskDTOList));
    }

    //getting specific task by code and not Id
    @GetMapping("/{taskCode}")
    public ResponseEntity<ResponseWrapper> getTaskByTaskCode(@PathVariable("taskCode") String taskCode) {

        TaskDTO taskDTO = taskService.findByTaskCode(taskCode);

        return ResponseEntity.ok(new ResponseWrapper("Tasks is successfully retrieved", taskDTO));
    }

    @PostMapping
    public ResponseEntity<ResponseWrapper> createTask(@RequestBody TaskDTO task) {

        taskService.save(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper("Task is successfully Created", 201));
    }

    @PutMapping("/{taskCode}")
    public ResponseEntity<ResponseWrapper> updateTask(@PathVariable("taskCode") String taskCode, @RequestBody TaskDTO task) {

        taskService.update(taskCode, task);

        return ResponseEntity.ok(new ResponseWrapper("Task is successfully Updated"));
    }

    @DeleteMapping("/{taskCode}")
    public ResponseEntity<ResponseWrapper> deleteTask(@PathVariable("taskCode") String taskCode){

        taskService.delete(taskCode);

        return ResponseEntity.ok(new ResponseWrapper("Task is successfully Deleted"));
    }

    //finding pending tasks
    @GetMapping("/employee/pending-tasks")
    public ResponseEntity<ResponseWrapper> employeePendingTasks() {

        //getting tasks that are not completed ie. pending tasks
        List<TaskDTO> taskDTOList= taskService.listAllTasksByStatusIsNot(Status.COMPLETE);

        return ResponseEntity.ok(new ResponseWrapper("Tasks are successfully Deleted", taskDTOList));
    }

    //finding completed tasks
    @GetMapping("/employee/archive")
    public ResponseEntity<ResponseWrapper> employeeArchivedTasks() {

        List<TaskDTO> taskDTOList= taskService.listAllTasksByStatus(Status.COMPLETE);

        return ResponseEntity.ok(new ResponseWrapper("Tasks are successfully Deleted", taskDTOList));
    }
@PutMapping("/employee/update/{taskCode}")
    public ResponseEntity<ResponseWrapper> employeeUpdateTask(@PathVariable("taskCode") String taskCode, @RequestBody TaskDTO task){

        taskService.update(taskCode, task);

    return ResponseEntity.ok(new ResponseWrapper("Task is successfully Deleted"));
}



}