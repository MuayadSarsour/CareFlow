package com.careflow.controller;

import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.servlet.http.HttpServletRequest;

import com.careflow.entity.Role;

@Controller
public class DashboardController {

    // Opened after login: sends each role to its own home page
    @GetMapping("/dashboard")
    public String dashboard(HttpServletRequest request) {
        for (Role role : Role.values()) {
            if (request.isUserInRole(role.name())) {
                return "redirect:/" + role.name().toLowerCase(Locale.ROOT);
            }
        }
        return "redirect:/";
    }

    @GetMapping("/patient")
    public String patientHome(Model model) {
        model.addAttribute("heading", "Patient Home");
        return "dashboard";
    }

    @GetMapping("/doctor")
    public String doctorHome(Model model) {
        model.addAttribute("heading", "Doctor Home");
        return "dashboard";
    }

    @GetMapping("/receptionist")
    public String receptionistHome(Model model) {
        model.addAttribute("heading", "Reception Home");
        return "dashboard";
    }

    @GetMapping("/admin")
    public String adminHome(Model model) {
        model.addAttribute("heading", "Admin Home");
        return "dashboard";
    }

    // Accepts every method, because a blocked POST is forwarded here as a POST
    @RequestMapping("/access-denied")
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String accessDenied() {
        return "access-denied";
    }
}
