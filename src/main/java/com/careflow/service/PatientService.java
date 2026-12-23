package com.careflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careflow.entity.Patient;
import com.careflow.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient addPatient(Patient patient) {
    if (patientRepository.findByNationalId(
            patient.getNationalId()).isPresent()) {
        throw new IllegalArgumentException(
            "This National ID is already registered.");
    }

    return patientRepository.save(patient);
}

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found"));
    }

    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient patient = getPatientById(id);

        patient.setName(updatedPatient.getName());
        patient.setNationalId(updatedPatient.getNationalId());
        patient.setPhone(updatedPatient.getPhone());
        patient.setBloodType(updatedPatient.getBloodType());

        return patientRepository.save(patient);
    }

    public void deletePatient(Long id) {
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }
}