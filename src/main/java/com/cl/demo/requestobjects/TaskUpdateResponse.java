package com.cl.demo.responseobjects;

import com.cl.demo.entities.Task;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskUpdateResponse {

    private String taskId;

    private String title;

    private String description;

    private String taskNumber;

    private String taskStatus;

    private String dueDate;

    private Boolean isAssigned;


    public static TaskUpdateResponse convert(Task task) {

        TaskUpdateResponse response =
                new TaskUpdateResponse();


        response.setTaskId(
                task.getId().toString()
        );


        response.setTitle(
                task.getTitle()
        );


        response.setDescription(
                task.getDescription()
        );


        response.setTaskNumber(
                task.getTaskNumber()
        );


        if (task.getTaskStatus() != null) {

            response.setTaskStatus(
                    task.getTaskStatus().toString()
            );
        }


        if (task.getDueDate() != null) {

            response.setDueDate(
                    task.getDueDate().toString()
            );
        }


        response.setIsAssigned(
                task.getIsAssigned()
        );


        return response;
    }
}