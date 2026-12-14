package org.example.restapipractice.CustomException;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long taskId) {
        System.out.println("Task with task ID " + taskId + " not found.");
    }
}
