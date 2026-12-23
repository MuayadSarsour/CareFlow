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
import com.careflow.service.PatientService;

@ExtendWith(MockitoExtension.class)
class PatientControllerTest {

    @Mock
    private PatientService patientService;

    private PatientController controller;

    private Model model;

    @BeforeEach
    void setUp() {
        controller = new PatientController(patientService);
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

        String view = controller.savePatient(patient, model);

        assertEquals("register", view);
        assertEquals("National ID must contain 9 digits.", model.getAttribute("error"));
        verifyNoInteractions(patientService);
    }

    @Test
    void savePatientRejectsMissingNationalId() {
        Patient patient = validPatient();
        patient.setNationalId(null);

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("National ID must contain 9 digits.", model.getAttribute("error"));
        verifyNoInteractions(patientService);
    }

    @Test
    void savePatientRejectsInvalidPhone() {
        Patient patient = validPatient();
        patient.setPhone("123");

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("Invalid phone number.", model.getAttribute("error"));
        verifyNoInteractions(patientService);
    }

    @Test
    void savePatientRejectsBlankName() {
        Patient patient = validPatient();
        patient.setName("   ");

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("Full name is required.", model.getAttribute("error"));
        verifyNoInteractions(patientService);
    }

    @Test
    void savePatientRejectsInvalidBloodType() {
        Patient patient = validPatient();
        patient.setBloodType("X");

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("Please select a valid blood type.", model.getAttribute("error"));
        verifyNoInteractions(patientService);
    }

    @Test
    void savePatientRegistersAValidPatient() {
        Patient patient = validPatient();
        when(patientService.addPatient(patient)).thenReturn(patient);

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("Patient registered successfully!", model.getAttribute("success"));
        verify(patientService).addPatient(patient);
    }

    @Test
    void savePatientShowsTheMessageWhenNationalIdIsAlreadyRegistered() {
        Patient patient = validPatient();
        when(patientService.addPatient(patient))
                .thenThrow(new IllegalArgumentException("This National ID is already registered."));

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("This National ID is already registered.", model.getAttribute("error"));
    }

    @Test
    void savePatientShowsAGeneralMessageWhenSavingFails() {
        Patient patient = validPatient();
        when(patientService.addPatient(patient)).thenThrow(new RuntimeException("Database is down"));

        assertEquals("register", controller.savePatient(patient, model));
        assertEquals("Registration failed. Please check your information.", model.getAttribute("error"));
    }
}
