package javaproject.task_manager_app.service.implementation;

import javaproject.task_manager_app.dto.TaskDto;
import javaproject.task_manager_app.entity.Task;
import javaproject.task_manager_app.repository.TaskRepository;
import javaproject.task_manager_app.service.TaskService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TaskDto> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map((task)->modelMapper.map(task,TaskDto.class)).collect(Collectors.toList());
    }

    @Override
    public void createTask(TaskDto taskDto) {
       Task task = modelMapper.map(taskDto,Task.class);
        taskRepository.save(task);
    }

    @Override
    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id).get();
        TaskDto taskDto = modelMapper.map(task, TaskDto.class);
        return taskDto;
    }

    @Override
    public void updateTask(TaskDto taskDto) {
        taskRepository.save(modelMapper.map(taskDto, Task.class));
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
