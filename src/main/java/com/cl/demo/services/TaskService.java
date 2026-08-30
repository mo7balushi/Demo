package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.entities.Task;
import com.cl.demo.requestobjects.TaskCreateRequest;
import com.cl.demo.requestobjects.TaskUpdateRequest;
import com.cl.demo.utils.HelperUtils;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {


    public static final String TASK_SAVED =
            "Task saved";

    public static final String TASK_NOT_FOUND =
            "Task not found";


    // =========================
    // ADD TASK
    // =========================
    public Map<String, String> addTask(TaskCreateRequest request) {


        Map<String, String> response =
                new HashMap<>();


        Task task = new Task();


        task.setId(
                UUID.randomUUID()
        );


        task.setIsActive(
                Boolean.TRUE
        );


        task.setCreatedDate(
                new Date()
        );


        task.setTaskNumber(
                generateTaskNumber()
        );


        task.setTitle(
                request.getTitle()
        );


        task.setDescription(
                request.getDescription()
        );


        task.setDueDate(
                request.getDueDate()
        );


        task.setStartDate(
                request.getStartDate()
        );


        task.setTaskStatus(
                request.getTaskStatus()
        );


        task.setIsAssigned(
                request.getIsAssigned()
        );


        Boolean result =
                DemoApplication.Task_List.add(task);



        if(result){

            response.put(
                    "response",
                    TASK_SAVED
            );
        }


        return response;
    }




    // =========================
    // GENERATE TASK NUMBER
    // =========================
    public String generateTaskNumber(){

        int number =
                DemoApplication.Task_List.size() + 1;


        return "TASK-" + number;
    }





    // =========================
    // GET TASK BY ID
    // =========================
    public Task getTaskById(String uuid){


        for(Task task : DemoApplication.Task_List){


            if(task.getId() != null
                    && task.getId().toString().equals(uuid)
                    && Boolean.TRUE.equals(task.getIsActive())){


                return task;
            }
        }


        return new Task();
    }





    // =========================
    // GET ALL TASKS
    // =========================
    public List<Task> getAllTasks(){


        List<Task> activeTasks =
                new ArrayList<>();


        for(Task task : DemoApplication.Task_List){


            if(Boolean.TRUE.equals(task.getIsActive())){

                activeTasks.add(task);
            }
        }


        return activeTasks;
    }





    // =========================
    // UPDATE TASK
    // =========================
    public Task updateTask(TaskUpdateRequest request){


        Task task =
                getTaskById(request.getUuid());



        if(task.getId() == null){

            return task;
        }



        task.setTitle(
                HelperUtils.compare(
                        task.getTitle(),
                        request.getTitleToUpdate()
                )
        );



        task.setDescription(
                HelperUtils.compare(
                        task.getDescription(),
                        request.getDescriptionToUpdate()
                )
        );



        if(request.getDueDateToUpdate() != null){

            task.setDueDate(
                    request.getDueDateToUpdate()
            );
        }



        if(request.getTaskStatusToUpdate() != null){

            task.setTaskStatus(
                    request.getTaskStatusToUpdate()
            );
        }



        if(request.getIsAssignedToUpdate() != null){

            task.setIsAssigned(
                    request.getIsAssignedToUpdate()
            );
        }



        task.setUpdatedDate(
                new Date()
        );


        return task;
    }





    // =========================
    // DELETE TASK
    // =========================
    public Boolean deleteById(String uuid){



        Task task =
                getTaskById(uuid);



        if(task.getId() == null){

            return false;
        }



        task.setIsActive(
                Boolean.FALSE
        );


        task.setUpdatedDate(
                new Date()
        );


        return true;
    }


}