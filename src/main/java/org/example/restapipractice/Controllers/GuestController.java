package org.example.restapipractice.Controllers;

import org.example.restapipractice.Repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/guest")
public class GuestController {

    private TaskRepository taskRepository;

    public GuestController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping("/")
    public String createTask() {
        return "dashboard";
    }


}
