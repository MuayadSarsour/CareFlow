package com.careflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import com.careflow.entity.Patient;
import com.careflow.service.EmailAlreadyExistsException;
import com.careflow.service.RegistrationService;

@ExtendWith(MockitoExtension.class)
class PatientControllerTest {

    private static final String EMAIL = "ahmad@example.com";
    private static final String PASSWORD = "secret-123";

    @Mock
    private RegistrationService registrationService;

    private PatientController controller;

    private Model model;

    @BeforeEach
    void setUp() {
        controller = new PatientController(registrationService);
        model = new ExtendedModelMap();
    }

    private Patient validPatient() {
        return new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");
    }

    @Test
    void registerShowsTheRegisterPage() {
        assertEquals("register", controller.register());
    }

    @Test
    void savePatientRejectsNationalIdThatIsNotNineDigits() {
        Patient patient = validPatient();
        patient.setNationalId("12345");

        String view = controller.savePatient(patient, EMAIL, PASSWORD, model);

        assertEquals("register", view);
        assertEquals("National ID must contain 9 digits.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRejectsMissingNationalId() {
        Patient patient = validPatient();
        patient.setNationalId(null);

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("National ID must contain 9 digits.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRejectsInvalidPhone() {
        Patient patient = validPatient();
        patient.setPhone("123");

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("Invalid phone number.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRejectsBlankName() {
        Patient patient = validPatient();
        patient.setName("   ");

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("Full name is required.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRejectsInvalidBloodType() {
        Patient patient = validPatient();
        patient.setBloodType("X");

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("Please select a valid blood type.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRegistersAValidPatient() {
        Patient patient = validPatient();
        when(registrationService.registerPatient(patient, EMAIL, PASSWORD)).thenReturn(patient);

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("Patient registered successfully!", model.getAttribute("success"));
        verify(registrationService).registerPatient(patient, EMAIL, PASSWORD);
    }

    @Test
    void savePatientShowsTheMessageWhenNationalIdIsAlreadyRegistered() {
        Patient patient = validPatient();
        when(registrationService.registerPatient(patient, EMAIL, PASSWORD))
                .thenThrow(new IllegalArgumentException("This National ID is already registered."));

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("This National ID is already registered.", model.getAttribute("error"));
    }

    @Test
    void savePatientShowsAGeneralMessageWhenSavingFails() {
        Patient patient = validPatient();
        when(registrationService.registerPatient(patient, EMAIL, PASSWORD))
                .thenThrow(new RuntimeException("Database is down"));

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("Registration failed. Please check your information.", model.getAttribute("error"));
    }

    @Test
    void savePatientRejectsInvalidEmail() {
        assertEquals("register", controller.savePatient(validPatient(), "not-an-email", PASSWORD, model));
        assertEquals("Please enter a valid email.", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientRejectsShortPassword() {
        assertEquals("register", controller.savePatient(validPatient(), EMAIL, "1234567", model));
        assertEquals("Password must be at least 8 characters", model.getAttribute("error"));
        verifyNoInteractions(registrationService);
    }

    @Test
    void savePatientShowsALoginLinkWhenEmailIsAlreadyRegistered() {
        Patient patient = validPatient();
        when(registrationService.registerPatient(patient, EMAIL, PASSWORD))
                .thenThrow(new EmailAlreadyExistsException());

        assertEquals("register", controller.savePatient(patient, EMAIL, PASSWORD, model));
        assertEquals("An account with this email already exists", model.getAttribute("error"));
        assertEquals(true, model.getAttribute("showLoginLink"));
    }
}
