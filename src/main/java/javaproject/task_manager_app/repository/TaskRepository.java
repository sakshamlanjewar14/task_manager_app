package javaproject.task_manager_app.repository;

import javaproject.task_manager_app.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
