package javaproject.task_manager_app.controller;

import javaproject.task_manager_app.dto.TaskDto;
import javaproject.task_manager_app.service.TaskService;

import lombok.AllArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class TaskController {

    private final TaskService taskService;

    //Method Level Security
//    for giving access permission to both user and admin----@PreAuthorize()
//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/tasks")
    public String getAllTasks(Model model){
        List<TaskDto> tasks = taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks/taskList";
    }

//    for giving access permission to the admin-----@PreAuthorize()
//    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/tasks")
    public String saveTask(@ModelAttribute("task")TaskDto taskDto, Model model){
        //save logic
        taskService.createTask(taskDto);
        return "redirect:/tasks?success";
    }


    @GetMapping("/createTask")
    public String createTaskForm(Model model){
        TaskDto taskDto = new TaskDto();
        model.addAttribute("task", taskDto);
        return "tasks/createTask.html";
    }

    // for giving access permission to the admin-----@PreAuthorize()
//   @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/tasks/delete/{id}")
    public  String deleteTask(@PathVariable("id") Long id){      //@pathVariable----getting path value
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/edit/{id}")
    public String editTask(@PathVariable("id") Long id, Model model){
        TaskDto taskDto = taskService.getTaskById(id);
        model.addAttribute("task",taskDto);
        return "tasks/editTask";
    }

//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/tasks/{id}")
    public String updateTask(@PathVariable("id") Long id, @ModelAttribute("task") TaskDto taskDto){
        taskDto.setId(id);
        taskService.updateTask(taskDto);
        return "redirect:/tasks?updated";
    }
}
