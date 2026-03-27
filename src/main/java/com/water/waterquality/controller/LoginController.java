package com.water.waterquality.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.water.waterquality.model.User;
import com.water.waterquality.repository.UserRepository;

@Controller
public class LoginController {

    @Autowired
    private UserRepository repo;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model,
                        jakarta.servlet.http.HttpSession session) {

        User user = repo.findByUsername(username);

        if(user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user);   // ✅ store full object
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }
}