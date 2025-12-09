package org.example.library4.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.library4.model.User;
import org.example.library4.service.XmlUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final XmlUserService userService;

    @GetMapping("/login")
    public String loginPage(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        User user = userService.findUser(username);

        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "Неверный логин или пароль");
            return "login";
        }

        session.setAttribute("currentUser", user);
        return "redirect:/" + user.getRole().name().toLowerCase();
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}