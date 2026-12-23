package com.careflow.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.careflow.entity.Patient;
import com.careflow.entity.Role;
import com.careflow.entity.User;
import com.careflow.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class RegistrationServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PatientService patientService;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private final Patient patient = new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");

    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        registrationService = new RegistrationService(userRepository, patientService, passwordEncoder);
    }

    @Test
    void registerPatientCreatesALinkedAccountWithAHashedPassword() {
        when(userRepository.save(any(User.class))).thenAnswer(call -> call.getArgument(0));
        when(patientService.addPatient(patient)).thenReturn(patient);

        Patient saved = registrationService.registerPatient(patient, " Ahmad@Example.com ", "secret-123");

        assertSame(patient, saved);
        User user = saved.getUser();
        assertEquals("ahmad@example.com", user.getEmail());
        assertEquals(Role.PATIENT, user.getRole());
        assertNotEquals("secret-123", user.getPassword());
        assertTrue(passwordEncoder.matches("secret-123", user.getPassword()));
    }

    @Test
    void registerPatientRejectsAnEmailThatIsAlreadyRegistered() {
        when(userRepository.existsByEmail("ahmad@example.com")).thenReturn(true);

        EmailAlreadyExistsException error = assertThrows(EmailAlreadyExistsException.class,
                () -> registrationService.registerPatient(patient, "Ahmad@Example.com", "secret-123"));

        assertEquals("An account with this email already exists", error.getMessage());
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(patientService);
    }
}
