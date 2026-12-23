package com.careflow.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.careflow.entity.Patient;
import com.careflow.entity.Role;
import com.careflow.entity.User;
import com.careflow.repository.UserRepository;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PatientService patientService;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(UserRepository userRepository,
                               PatientService patientService,
                               PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.patientService = patientService;
        this.passwordEncoder = passwordEncoder;
    }

    // One transaction: if saving the patient fails, the account is not created either
    @Transactional
    public Patient registerPatient(Patient patient, String email, String password) {
        String normalizedEmail = User.normalizeEmail(email);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException();
        }

        User user = userRepository.save(
                new User(normalizedEmail, passwordEncoder.encode(password), Role.PATIENT));

        patient.setUser(user);
        return patientService.addPatient(patient);
    }
}
