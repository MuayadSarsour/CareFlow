
package com.careflow.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.careflow.entity.Doctor;
import com.careflow.service.DoctorService;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Display all doctors or search by name
    @GetMapping
    public String listDoctors(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword == null || keyword.trim().isEmpty()) {
            model.addAttribute("doctors", doctorService.getAllDoctors());
        } else {
            model.addAttribute("doctors",
                    doctorService.searchDoctors(keyword.trim()));
        }

        model.addAttribute("keyword", keyword);
        return "doctors/list";
    }

    // Display the form for adding a doctor
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctors/form";
    }

    // Save a new doctor
    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctorService.addDoctor(doctor);
        return "redirect:/doctors";
    }

    // Display the form for editing a doctor
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        return "doctors/form";
    }

    // Update an existing doctor
    @PostMapping("/update/{id}")
    public String updateDoctor(@PathVariable Long id,
                               @ModelAttribute Doctor doctor) {
        doctorService.updateDoctor(id, doctor);
        return "redirect:/doctors";
    }

    // Deactivate a doctor
    @PostMapping("/deactivate/{id}")
    public String deactivateDoctor(@PathVariable Long id) {
        doctorService.deactivateDoctor(id);
        return "redirect:/doctors";
    }

    // Activate a doctor
    @PostMapping("/activate/{id}")
    public String activateDoctor(@PathVariable Long id) {
        doctorService.activateDoctor(id);
        return "redirect:/doctors";
    }
}
