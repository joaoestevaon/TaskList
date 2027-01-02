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

    public TasksModel createTask(TasksModel task) {
        return tasksRepository.save(task);
    }

    public TasksModel updateTask(TasksModel task, Long id) {
        Optional<TasksModel> existsTask = tasksRepository.findById(id);
        if (existsTask.isPresent()) {
            TasksModel tasksUpdated = existsTask.get();
            tasksUpdated.setName(task.getName());
            tasksUpdated.setDescription(task.getDescription());
            tasksUpdated.setDificulty(task.getDificulty());
            tasksUpdated.setStatus(task.isStatus());
            tasksUpdated.setTime(task.getTime());
            tasksUpdated.setType(task.getType());
            return tasksRepository.save(tasksUpdated);
        }
        return null;
    }

    public void deleteTask(Long id) {
        tasksRepository.deleteById(id);
    }
}
