package javaproject.task_manager_app.service;

import javaproject.task_manager_app.dto.UserDto;
import javaproject.task_manager_app.entity.User;

import java.util.List;

public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();
}
