package org.example.restapipractice.Controllers;

import jakarta.servlet.http.HttpSession;
import org.example.restapipractice.DTO.CreateTaskRequest;
import org.example.restapipractice.DTO.TaskResponse;
import org.example.restapipractice.DTO.UpdateTaskRequest;
import org.example.restapipractice.Repository.TaskRepository;
import org.example.restapipractice.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private TaskService taskService;


    @Autowired
    public TaskController(TaskService taskService, TaskRepository taskRepository) {
        this.taskService = taskService;

        this.taskRepository = taskRepository;
    }

    @GetMapping("/{userId}/tasks")
    public ResponseEntity<List<TaskResponse>> findAllByUser(@PathVariable Long userId) {
        List<TaskResponse> responses = taskService.findAllByUser(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById(@PathVariable Long id) {

        return taskService.getTaskById(id);
    }

    @GetMapping("/{userId}")
    public TaskResponse findTaskByUser(@PathVariable Long userId) {
        TaskResponse response = taskService.findTaskByUser(userId);
        return response;
    }

    @PostMapping
    public String createTask(@ModelAttribute CreateTaskRequest taskRequest, HttpSession sesh,
                             BindingResult bindingResult)
            throws IllegalStateException {

        Boolean isGuest = (Boolean) sesh.getAttribute("guest");
        if (bindingResult.hasErrors())
            return "dashboard";

        if (Boolean.TRUE.equals(isGuest)) {
            List<CreateTaskRequest> guestTasks =
                    (List<CreateTaskRequest>) sesh.getAttribute("guestTasks");

            if (guestTasks == null) {
                guestTasks = new ArrayList<>();
            }

            guestTasks.add(taskRequest);
            sesh.setAttribute("guestTasks", guestTasks);
        } else {
            Long userId = (Long) sesh.getAttribute("userId");
            System.out.println("Task name: " + taskRequest.name());
            taskService.createTask(taskRequest, userId);

        }


        return "redirect:/dashboard";
    }

    @PostMapping("/users/{userId}")
    public TaskResponse createTaskPerUser(@PathVariable
                                          Long userId, @RequestBody CreateTaskRequest taskRequest) {
        //System.out.println("Controller Reached");
        return taskService.createTaskPerUser(userId, taskRequest);
    }



    @PatchMapping("/users/{userId}/tasks/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(
            @ModelAttribute UpdateTaskRequest updateTaskRequest, @PathVariable Long userId,
            @PathVariable Long taskId) {
        TaskResponse taskResponse = taskService.updateTask(updateTaskRequest, userId, taskId);

        return ResponseEntity.status(HttpStatus.SEE_OTHER)
                .location(URI.create("/dashboard"))
                        .build();
    }


    @GetMapping("/users/{userId}/tasks/{taskId}/edit")
    public String showEditForm(
            @PathVariable Long userId,
            @PathVariable Long taskId,
            Model model) {

        String formAction = (userId != null && taskId != null)
                ? "/tasks/" + userId + "/tasks/" + taskId
                : "/dashboard";
        TaskResponse task = taskService.getTaskById(userId, taskId);


        model.addAttribute("task", task);
        model.addAttribute("taskId", taskId);

        model.addAttribute("userId", userId);

        model.addAttribute("formAction", formAction);

        return "edit-task";
    }
}




