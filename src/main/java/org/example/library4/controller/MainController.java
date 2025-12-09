package org.example.library4.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.library4.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/librarian")
    public String librarianPanel(HttpSession session, Model model) {
        User user = (User) session.getAttribute("currentUser");
        if (user == null || !user.getRole().name().equals("LIBRARIAN")) {
            return "redirect:/auth/login";
        }
        model.addAttribute("user", user);
        return "librarian";
    }

    @GetMapping("/visitor")
    public String visitorPanel(HttpSession session, Model model) {
        User user = (User) session.getAttribute("currentUser");
        if (user == null || !user.getRole().name().equals("VISITOR")) {
            return "redirect:/auth/login";
        }
        model.addAttribute("user", user);
        return "visitor";
    }
}