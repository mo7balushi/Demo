package com.cl.demo.controllers;


import com.cl.demo.entities.Task;
import com.cl.demo.requestobjects.TaskCreateRequest;
import com.cl.demo.requestobjects.TaskUpdateRequest;
import com.cl.demo.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("task")
public class TaskController {


    @Autowired
    public TaskService taskService;



    // =========================
    // ADD TASK
    // =========================
    @PostMapping("add")
    public Map<String,String> addTask(
            @RequestBody TaskCreateRequest request
    ){

        return taskService.addTask(request);
    }





    // =========================
    // GET TASK BY ID
    // =========================
    @GetMapping("getById")
    public Task getTaskById(
            @RequestParam String uuid
    ){

        return taskService.getTaskById(uuid);
    }





    // =========================
    // GET ALL TASKS
    // =========================
    @GetMapping("getAll")
    public List<Task> getAllTasks(){

        return taskService.getAllTasks();
    }





    // =========================
    // UPDATE TASK
    // =========================
    @PutMapping("update")
    public Task updateTask(
            @RequestBody TaskUpdateRequest request
    ){

        return taskService.updateTask(request);
    }





    // =========================
    // DELETE TASK
    // =========================
    @DeleteMapping("deleteById")
    public Boolean deleteTask(
            @RequestParam String uuid
    ){

        return taskService.deleteById(uuid);
    }

}