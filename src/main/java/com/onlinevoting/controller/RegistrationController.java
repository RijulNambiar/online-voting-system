package com.onlinevoting.controller;

import com.onlinevoting.service.VoterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    private final VoterService voterService;

    public RegistrationController(VoterService voterService) {
        this.voterService = voterService;
    }

    @GetMapping("/register")
    public String showForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                            @RequestParam String voterIdNumber,
                            @RequestParam String email,
                            @RequestParam String password,
                            @RequestParam String confirmPassword,
                            Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }
        if (password.length() < 8) {
            model.addAttribute("error", "Password must be at least 8 characters long.");
            return "register";
        }

        try {
            voterService.register(fullName, voterIdNumber, email, password);
        } catch (VoterService.RegistrationException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }

        model.addAttribute("success", "Registration successful! You can now log in.");
        return "login";
    }
}
