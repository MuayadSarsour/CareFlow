
package com.careflow.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.careflow.entity.Appointment;
import com.careflow.entity.AppointmentStatus;
import com.careflow.entity.Doctor;
import com.careflow.entity.Patient;
import com.careflow.repository.AppointmentRepository;
import com.careflow.repository.DoctorRepository;
import com.careflow.repository.PatientRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Appointment bookAppointment(
            Long doctorId,
            Long patientId,
            LocalDate date,
            LocalTime time) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found"));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found"));

        if (!doctor.isActive()) {
            throw new IllegalArgumentException(
                    "Doctor is not available for booking");
        }

        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Cannot book an appointment in the past");
        }

        List<AppointmentStatus> blockingStatuses = List.of(
                AppointmentStatus.SCHEDULED,
                AppointmentStatus.IN_PROGRESS
        );

        List<Appointment> conflicts =
                appointmentRepository
                        .findByDoctorIdAndDateAndTimeAndStatusIn(
                                doctorId,
                                date,
                                time,
                                blockingStatuses
                        );

        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment at this time");
        }

        Appointment appointment =
                new Appointment(doctor, patient, date, time);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getDoctorAppointments(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public Appointment updateAppointmentStatus(
            Long appointmentId,
            AppointmentStatus newStatus) {

        Appointment appointment =
                appointmentRepository.findById(appointmentId)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Appointment not found"));

        appointment.setStatus(newStatus);

        return appointmentRepository.save(appointment);
    }
}
