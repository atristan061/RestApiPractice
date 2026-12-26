package org.example.restapipractice.Controllers;

import jakarta.servlet.http.HttpSession;
import org.example.restapipractice.DTO.CreateTaskRequest;
import org.example.restapipractice.DTO.TaskResponse;
import org.example.restapipractice.Service.TaskService;
import org.example.restapipractice.Service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {


    private final UserService userService;
    private final TaskService taskService;

    public DashboardController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping
    public String showDashboard(Model model, HttpSession sesh) {

            Boolean isGuest = (Boolean) sesh.getAttribute("guest");
            String displayName = (String) sesh.getAttribute("username");


        model.addAttribute("createTaskRequest", new CreateTaskRequest(
                null, null, null));

        if (Boolean.TRUE.equals(isGuest)) {
                model.addAttribute("displayName", "Guest");
                model.addAttribute("isGuest", isGuest);
                List<CreateTaskRequest> guestTasks =
                        (List<CreateTaskRequest>) sesh.getAttribute("guestTasks");

                if (guestTasks == null) {
                    guestTasks = new ArrayList<>();
                }
                model.addAttribute("tasks", guestTasks);
                System.out.println("Hello from guest.get");
            }
            else if (displayName != null) {
                Long userId = (Long) sesh.getAttribute("userId");
//                TaskResponse task = taskService.findTaskByUser(userId);
                List<TaskResponse> tasks = taskService.findAllByUser(userId);

                model.addAttribute("tasks", taskService.findAllByUser((userId)));
                model.addAttribute("displayName", displayName);
                model.addAttribute("isGuest", false);

                for(TaskResponse task: tasks) {
                   model.addAttribute("taskId", task.taskId());

                }
                model.addAttribute("userId", userId);
//                model.addAttribute("taskId", task.taskId());

                } else
                    return "redirect:/";




        return "dashboard";
    }

}
