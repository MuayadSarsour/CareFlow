package com.careflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import com.careflow.entity.Doctor;
import com.careflow.service.DoctorService;

@ExtendWith(MockitoExtension.class)
class DoctorControllerTest {

    @Mock
    private DoctorService doctorService;

    private DoctorController controller;

    private Model model;

    @BeforeEach
    void setUp() {
        controller = new DoctorController(doctorService);
        model = new ExtendedModelMap();
    }

    private Doctor validDoctor() {
        return new Doctor("Dr. Sara Khalil", "Cardiology", "0599123456", new BigDecimal("80"));
    }

    // ---------- List and search ----------

    @Test
    void doctorsShowsAllDoctorsWhenThereIsNoKeyword() {
        List<Doctor> all = List.of(validDoctor());
        when(doctorService.getAllDoctors()).thenReturn(all);

        assertEquals("doctors", controller.doctors(null, model));
        assertSame(all, model.getAttribute("doctors"));
    }

    @Test
    void doctorsShowsAllDoctorsWhenTheKeywordIsBlank() {
        List<Doctor> all = List.of(validDoctor());
        when(doctorService.getAllDoctors()).thenReturn(all);

        assertEquals("doctors", controller.doctors("   ", model));
        assertSame(all, model.getAttribute("doctors"));
    }

    @Test
    void doctorsSearchesWhenAKeywordIsGiven() {
        List<Doctor> found = List.of(validDoctor());
        when(doctorService.searchDoctors("sara")).thenReturn(found);

        assertEquals("doctors", controller.doctors("sara", model));
        assertSame(found, model.getAttribute("doctors"));
        assertEquals("sara", model.getAttribute("keyword"));
    }

    // ---------- Add ----------

    @Test
    void addDoctorFormShowsAnEmptyDoctor() {
        assertEquals("add-doctor", controller.addDoctorForm(model));
        assertInstanceOf(Doctor.class, model.getAttribute("doctor"));
    }

    @Test
    void addDoctorSavesAValidDoctor() {
        assertEquals("redirect:/doctors", controller.addDoctor(validDoctor(), model));
        verify(doctorService).addDoctor(any(Doctor.class));
    }

    @Test
    void addDoctorRejectsBlankName() {
        Doctor doctor = validDoctor();
        doctor.setName(" ");

        assertEquals("add-doctor", controller.addDoctor(doctor, model));
        assertEquals("Doctor name is required.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void addDoctorRejectsMissingSpecialization() {
        Doctor doctor = validDoctor();
        doctor.setSpecialization(null);

        assertEquals("add-doctor", controller.addDoctor(doctor, model));
        assertEquals("Specialization is required.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void addDoctorRejectsInvalidPhone() {
        Doctor doctor = validDoctor();
        doctor.setPhone("12345");

        assertEquals("add-doctor", controller.addDoctor(doctor, model));
        assertEquals("Invalid phone number.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void addDoctorRejectsNegativeFee() {
        Doctor doctor = validDoctor();
        doctor.setConsultationFee(new BigDecimal("-5"));

        assertEquals("add-doctor", controller.addDoctor(doctor, model));
        assertEquals("Please enter a valid consultation fee.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void addDoctorShowsAMessageWhenSavingFails() {
        when(doctorService.addDoctor(any(Doctor.class))).thenThrow(new RuntimeException("Database is down"));

        assertEquals("add-doctor", controller.addDoctor(validDoctor(), model));
        assertEquals("Failed to add doctor.", model.getAttribute("error"));
    }

    // ---------- Edit ----------

    @Test
    void editDoctorFormShowsTheDoctor() {
        Doctor doctor = validDoctor();
        when(doctorService.getDoctorById(5L)).thenReturn(doctor);

        assertEquals("edit-doctor", controller.editDoctorForm(5L, model));
        assertSame(doctor, model.getAttribute("doctor"));
    }

    @Test
    void updateDoctorSavesAValidDoctor() {
        Doctor doctor = validDoctor();

        assertEquals("redirect:/doctors", controller.updateDoctor(5L, doctor, model));
        assertEquals(Long.valueOf(5L), doctor.getId());
        verify(doctorService).updateDoctor(5L, doctor);
    }

    @Test
    void updateDoctorRejectsBlankName() {
        Doctor doctor = validDoctor();
        doctor.setName("");

        assertEquals("edit-doctor", controller.updateDoctor(5L, doctor, model));
        assertEquals("Doctor name is required.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void updateDoctorRejectsBlankSpecialization() {
        Doctor doctor = validDoctor();
        doctor.setSpecialization(" ");

        assertEquals("edit-doctor", controller.updateDoctor(5L, doctor, model));
        assertEquals("Specialization is required.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void updateDoctorRejectsMissingPhone() {
        Doctor doctor = validDoctor();
        doctor.setPhone(null);

        assertEquals("edit-doctor", controller.updateDoctor(5L, doctor, model));
        assertEquals("Invalid phone number.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void updateDoctorRejectsMissingFee() {
        Doctor doctor = validDoctor();
        doctor.setConsultationFee(null);

        assertEquals("edit-doctor", controller.updateDoctor(5L, doctor, model));
        assertEquals("Please enter a valid consultation fee.", model.getAttribute("error"));
        verifyNoInteractions(doctorService);
    }

    @Test
    void updateDoctorShowsAMessageWhenSavingFails() {
        Doctor doctor = validDoctor();
        when(doctorService.updateDoctor(5L, doctor)).thenThrow(new RuntimeException("Database is down"));

        assertEquals("edit-doctor", controller.updateDoctor(5L, doctor, model));
        assertEquals("Failed to update doctor.", model.getAttribute("error"));
    }
}
