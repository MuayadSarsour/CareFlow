package com.careflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careflow.entity.Doctor;
import com.careflow.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Doctor> getActiveDoctors() {
        return doctorRepository.findByActiveTrue();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found"));
    }

    public List<Doctor> searchDoctors(String keyword) {
        return doctorRepository
                .findByNameContainingIgnoreCase(keyword);
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor doctor = getDoctorById(id);

        doctor.setName(updatedDoctor.getName());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        doctor.setPhone(updatedDoctor.getPhone());
        doctor.setConsultationFee(updatedDoctor.getConsultationFee());

        return doctorRepository.save(doctor);
    }

    public void deactivateDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctor.setActive(false);
        doctorRepository.save(doctor);
    }
    public void activateDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctor.setActive(true);
        doctorRepository.save(doctor);
    }

}