package org.example.restapipractice.Service;

import org.example.restapipractice.CustomException.TaskNotFoundException;
import org.example.restapipractice.CustomException.UserNotFoundException;
import org.example.restapipractice.DTO.CreateTaskRequest;
import org.example.restapipractice.DTO.TaskResponse;
import org.example.restapipractice.DTO.UpdateTaskRequest;
import org.example.restapipractice.Entity.Task;
import org.example.restapipractice.Entity.User;
import org.example.restapipractice.Repository.TaskRepository;
import org.example.restapipractice.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {


    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    private TaskResponse toTaskResponse(Task task) {
        return new TaskResponse(
                task.getName(), task.getDescription(), task.getDueDate(),
                task.isCompleted(), task.getUser().getId(),
                task.getId()
        );
    }

    public List<TaskResponse> findAllByUser(Long userId) {
        if (!userRepository.existsById(userId))
            throw new UserNotFoundException(userId);


        List<Task> tasks = taskRepository.findAllByUser_Id(userId);

        List<TaskResponse> responses = new ArrayList<>();


        for (Task task: tasks) {
            TaskResponse response = toTaskResponse(task);
            responses.add(response);
            System.out.println("Hello from for each in taskService.findAllByUser");

        }
        System.out.println("List" + responses);
        return responses;

    }

    public TaskResponse getTaskById(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow();
        return toTaskResponse(task);
    }

    // For a GET request, client does NOT usually send a request DTO
    public TaskResponse getTaskById(Long userId, Long taskId) {
        Task task = taskRepository.findByUserIdAndId(userId, taskId);

        return toTaskResponse(task);


    }


    public TaskResponse createTask(CreateTaskRequest taskRequest, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow();
        Task task = new Task();

        task.setName(taskRequest.name());
        task.setDescription(taskRequest.description());
        task.setDueDate(taskRequest.dueDate());
        task.setCompleted(false);
        task.setUser(user);

        Task taskSaved = taskRepository.save(task);
        return toTaskResponse(taskSaved);

    }



    public TaskResponse findTaskByUser(Long userId) {
        Task task = taskRepository.findTaskByUser_Id(userId);
        System.out.println("task stats" + task.toString());

        return toTaskResponse(task);

    }

    public TaskResponse createTaskPerUser(Long userId, CreateTaskRequest taskRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));


        Task task = new Task();
        task.setDescription(taskRequest.description());
        task.setDueDate(taskRequest.dueDate());
        task.setUser(user);
        task.setCompleted(false);
        task.setName(task.getName());


        Task savedTask = taskRepository.save(task);

        return toTaskResponse(savedTask);
    }

    public TaskResponse updateTask(UpdateTaskRequest updateTaskRequest, Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        User user = userRepository.findUserById(userId);

        task.setDueDate(updateTaskRequest.dueDate());
        task.setName(updateTaskRequest.name());
        task.setDescription(updateTaskRequest.description());
        task.setCompleted(updateTaskRequest.completed());
        Task savedTask = taskRepository.save(task);

        return toTaskResponse(savedTask);

    }
}
