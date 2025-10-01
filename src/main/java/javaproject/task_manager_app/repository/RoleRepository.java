package javaproject.task_manager_app.repository;

import javaproject.task_manager_app.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository  extends JpaRepository<Role, Long> {

    Role findByName(String name);
}
