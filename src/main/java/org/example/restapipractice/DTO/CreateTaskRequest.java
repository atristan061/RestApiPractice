package org.example.restapipractice.DTO;

import jakarta.validation.constraints.NotBlank;

public record CreateTaskRequest(

        @NotBlank(message = "Description is required")
        String description,

        @NotBlank(message = "Due date is required")
        String dueDate,

        @NotBlank(message = "Task name is required")
        String name


) {


}
