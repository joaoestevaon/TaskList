package com.tasklist.project.Tasks;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    TasksService tasksService;

    TasksController(TasksService tasksService) {
        this.tasksService = tasksService;
    }

    @GetMapping("/hi")
    public String hi() {
        return "hi";
    }

    @GetMapping("/list")
    public List<TasksModel> listTasks() {
        return tasksService.listTasks();
    }

    @GetMapping("/list/{id}")
    public TasksModel listTask(@PathVariable Long id) {
        return tasksService.listTaskById(id);
    }

}
