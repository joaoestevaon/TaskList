package com.tasklist.project.Tasks;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class TasksService {

    private TasksRepository tasksRepository;

    TasksService(TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }

    public List<TasksModel> listTasks() {
        return tasksRepository.findAll();
    }

    public TasksModel listTaskById(Long id) {
        Optional<TasksModel> taskById = tasksRepository.findById(id);
        return taskById.orElse(null);
    }
}
