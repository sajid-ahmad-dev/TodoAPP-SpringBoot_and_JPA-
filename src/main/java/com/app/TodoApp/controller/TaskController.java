package com.app.TodoApp.controller;


import com.app.TodoApp.models.Task;
import com.app.TodoApp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
//@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    @GetMapping
    public String getTasks(Model model){
        List<Task> tasks=taskService.getAllTask();
        model.addAttribute("tasks",tasks);



        return "tasks";
    }
}
