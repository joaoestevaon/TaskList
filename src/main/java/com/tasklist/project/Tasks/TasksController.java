package com.tasklist.project.Tasks;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    TasksService tasksService;

    TasksController(TasksService tasksService) {
        this.tasksService = tasksService;
    }

    @GetMapping("/list")
    public List<TasksModel> listTasks() {
        return tasksService.listTasks();
    }

    @GetMapping("/list/{id}")
    public TasksModel listTask(@PathVariable Long id) {
        return tasksService.listTaskById(id);
    }

    @PostMapping("/create")
    public TasksModel createTask(@RequestBody TasksModel task) {
        return tasksService.createTask(task);
    }

    @PutMapping("/update/{id}")
    public TasksModel updateTask(@PathVariable Long id, @RequestBody TasksModel task) {
        return tasksService.updateTask(task, id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTask(@PathVariable Long id) {
        tasksService.deleteTask(id);
    }
}
