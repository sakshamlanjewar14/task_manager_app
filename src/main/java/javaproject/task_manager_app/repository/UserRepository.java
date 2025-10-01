package javaproject.task_manager_app.repository;

import javaproject.task_manager_app.entity.Role;
import javaproject.task_manager_app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}
