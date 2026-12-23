package com.careflow.controller;

import com.careflow.entity.Patient;
import com.careflow.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;

@Controller
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String savePatient(@ModelAttribute Patient patient,
            Model model) {
        if (patient.getNationalId() == null ||
                !patient.getNationalId().matches("[0-9]{9}")) {

            model.addAttribute("error",
                    "National ID must contain 9 digits.");

            return "register";
        }

        if (patient.getPhone() == null ||
                !patient.getPhone().matches("05[0-9]{8}")) {

            model.addAttribute("error",
                    "Invalid phone number.");

            return "register";
        }
        if (patient.getName() == null ||
                patient.getName().isBlank()) {

            model.addAttribute("error",
                    "Full name is required.");

            return "register";
        }

        if (patient.getBloodType() == null ||
                !patient.getBloodType().matches("(A|B|AB|O)[+-]")) {

            model.addAttribute("error",
                    "Please select a valid blood type.");

            return "register";
        }
   try {
    patientService.addPatient(patient);
    model.addAttribute("success",
        "Patient registered successfully!");
} catch (IllegalArgumentException e) {
    model.addAttribute("error", e.getMessage());
} catch (Exception e) {
    model.addAttribute("error",
        "Registration failed. Please check your information.");
}

        return "register";
    }
}