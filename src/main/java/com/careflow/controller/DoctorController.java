package com.careflow.controller;
import com.careflow.entity.Doctor;
import com.careflow.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/doctors")
    public String doctors(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("doctors",
                    doctorService.searchDoctors(keyword));
        } else {
            model.addAttribute("doctors",
                    doctorService.getAllDoctors());
        }

        model.addAttribute("keyword", keyword);

        return "doctors";
    }

    @GetMapping("/doctors/add")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add-doctor";
    }

    @PostMapping("/doctors/add")
public String addDoctor(
        @ModelAttribute Doctor doctor,
        Model model) {

    if (doctor.getName() == null ||
            doctor.getName().isBlank()) {
        model.addAttribute("error",
                "Doctor name is required.");
        return "add-doctor";
    }

    if (doctor.getSpecialization() == null ||
            doctor.getSpecialization().isBlank()) {
        model.addAttribute("error",
                "Specialization is required.");
        return "add-doctor";
    }

    if (doctor.getPhone() == null ||
            !doctor.getPhone().matches("05[0-9]{8}")) {
        model.addAttribute("error",
                "Invalid phone number.");
        return "add-doctor";
    }
if (doctor.getConsultationFee() == null ||
        doctor.getConsultationFee().signum() < 0) {

    model.addAttribute("error",
            "Please enter a valid consultation fee.");

    return "add-doctor";
}
    try {
        doctorService.addDoctor(new Doctor(
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getPhone(),
                doctor.getConsultationFee()));

    } catch (Exception e) {
        model.addAttribute("error",
                "Failed to add doctor.");
        return "add-doctor";
    }

    return "redirect:/doctors";
}
    @GetMapping("/doctors/edit/{id}")
    public String editDoctorForm(
            @PathVariable("id") Long id,
            Model model) {

        model.addAttribute("doctor",
                doctorService.getDoctorById(id));

        return "edit-doctor";
    }

   @PostMapping("/doctors/edit/{id}")
public String updateDoctor(
        @PathVariable("id") Long id,
        @ModelAttribute Doctor doctor,
        Model model) {

    doctor.setId(id);

    if (doctor.getName() == null ||
            doctor.getName().isBlank()) {
        model.addAttribute("error",
                "Doctor name is required.");
        return "edit-doctor";
    }

    if (doctor.getSpecialization() == null ||
            doctor.getSpecialization().isBlank()) {
        model.addAttribute("error",
                "Specialization is required.");
        return "edit-doctor";
    }

    if (doctor.getPhone() == null ||
            !doctor.getPhone().matches("05[0-9]{8}")) {
        model.addAttribute("error",
                "Invalid phone number.");
        return "edit-doctor";
    }

    if (doctor.getConsultationFee() == null ||
            doctor.getConsultationFee().signum() < 0) {
        model.addAttribute("error",
                "Please enter a valid consultation fee.");
        return "edit-doctor";
    }

    try {
        doctorService.updateDoctor(id, doctor);
    } catch (Exception e) {
        model.addAttribute("error",
                "Failed to update doctor.");
        return "edit-doctor";
    }

    return "redirect:/doctors";
}
}