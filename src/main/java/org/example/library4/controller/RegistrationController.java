package org.example.library4.controller;

import lombok.RequiredArgsConstructor;
import org.example.library4.model.Role;
import org.example.library4.model.User;
import org.example.library4.service.XmlUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final XmlUserService userService;

    @GetMapping
    public String registerPage() {
        return "register";
    }

    @PostMapping
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role,
            Model model) {

        if (userService.userExists(username)) {
            model.addAttribute("error", "Логин уже занят");
            return "register";
        }

        User user = new User(username, password, Role.valueOf(role));
        userService.registerUser(user);

        model.addAttribute("success", "Регистрация успешна! Можете войти.");
        return "redirect:/auth/login";
    }
}