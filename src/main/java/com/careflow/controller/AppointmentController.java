
package com.careflow.controller;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.careflow.service.AppointmentService;
import com.careflow.service.DoctorService;
import com.careflow.service.PatientService;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final PatientService patientService;

    public AppointmentController(
            AppointmentService appointmentService,
            DoctorService doctorService,
            PatientService patientService) {

        this.appointmentService = appointmentService;
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    // Display all appointments
    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments",
                appointmentService.getAllAppointments());

        return "appointments/list";
    }

    // Display the appointment booking form
    @GetMapping("/new")
    public String showBookingForm(Model model) {

        model.addAttribute("doctors",
                doctorService.getActiveDoctors());

        model.addAttribute("patients",
                patientService.getAllPatients());

        return "appointments/form";
    }

    // Save a new appointment
    @PostMapping("/save")
    public String saveAppointment(
            @RequestParam Long doctorId,
            @RequestParam Long patientId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
            LocalTime time) {

        appointmentService.bookAppointment(
                doctorId,
                patientId,
                date,
                time
        );

        return "redirect:/appointments";
    }

}
