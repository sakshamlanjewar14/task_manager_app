package javaproject.task_manager_app.service;

import javaproject.task_manager_app.dto.TaskDto;

import java.util.List;


public interface TaskService {
    List<TaskDto>getAllTasks();
    void createTask(TaskDto taskDto);
    TaskDto getTaskById(Long id);
    void updateTask(TaskDto taskDto);

    void deleteTask(Long id);
}
