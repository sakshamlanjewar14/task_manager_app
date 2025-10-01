package javaproject.task_manager_app.controller;

import jakarta.validation.Valid;
import javaproject.task_manager_app.dto.UserDto;
import javaproject.task_manager_app.entity.User;
import javaproject.task_manager_app.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class  AuthController {

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model){
        UserDto user = new UserDto();
        model.addAttribute("user", user);
        return "/users/register";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model){
        return "/users/login";
    }

    @PostMapping("/register/save")
    public String registration(@Valid @ModelAttribute("user") UserDto userDto, BindingResult result, Model model){
        //check the duplicate user
        User existingUser = userService.findUserByEmail(userDto.getEmail());
        if(existingUser!= null && existingUser.getEmail()!=null && !existingUser.getEmail().isEmpty()){
            result.rejectValue("email",null, "There Is Already An Account Register With The Same Email");
        }
        //form validation
        if (result.hasErrors()){
            model.addAttribute("user",userDto);
            return "users/register";
        }
        userService.saveUser(userDto);
        return "redirect:/register?success";
    }

    @GetMapping("/users")
    public String showAllUsers(Model model){
        List<UserDto> users = userService.findAllUsers();
        model.addAttribute("users", users);
        return "users/user_list";
    }
}
