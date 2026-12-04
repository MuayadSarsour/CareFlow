package com.careflow.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.careflow.entity.Doctor;
import com.careflow.repository.DoctorRepository;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorService doctorService;

    private Doctor sampleDoctor() {
        return new Doctor("Dr. Sara Ali", "Cardiology", "0599000001", new BigDecimal("50.00"));
    }

    @Test
    void addDoctorSavesTheDoctor() {
        Doctor doctor = sampleDoctor();
        when(doctorRepository.save(doctor)).thenReturn(doctor);

        assertSame(doctor, doctorService.addDoctor(doctor));
        verify(doctorRepository).save(doctor);
    }

    @Test
    void getAllDoctorsReturnsEveryDoctor() {
        when(doctorRepository.findAll()).thenReturn(List.of(sampleDoctor(), sampleDoctor()));

        assertEquals(2, doctorService.getAllDoctors().size());
    }

    @Test
    void getActiveDoctorsReturnsOnlyActiveDoctors() {
        when(doctorRepository.findByActiveTrue()).thenReturn(List.of(sampleDoctor()));

        assertEquals(1, doctorService.getActiveDoctors().size());
    }

    @Test
    void getDoctorByIdReturnsTheDoctor() {
        Doctor doctor = sampleDoctor();
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));

        assertSame(doctor, doctorService.getDoctorById(1L));
    }

    @Test
    void getDoctorByIdFailsWhenTheDoctorDoesNotExist() {
        when(doctorRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException error =
                assertThrows(IllegalArgumentException.class, () -> doctorService.getDoctorById(99L));
        assertEquals("Doctor not found", error.getMessage());
    }

    @Test
    void searchDoctorsSearchesByName() {
        when(doctorRepository.findByNameContainingIgnoreCase("sara")).thenReturn(List.of(sampleDoctor()));

        List<Doctor> result = doctorService.searchDoctors("sara");

        assertEquals(1, result.size());
        assertEquals("Dr. Sara Ali", result.get(0).getName());
    }

    @Test
    void updateDoctorCopiesTheNewDetailsAndSaves() {
        Doctor existing = sampleDoctor();
        Doctor changes = new Doctor("Dr. Sara Ahmad", "Neurology", "0598000009", new BigDecimal("65.00"));
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(doctorRepository.save(existing)).thenReturn(existing);

        Doctor updated = doctorService.updateDoctor(1L, changes);

        assertSame(existing, updated);
        assertEquals("Dr. Sara Ahmad", updated.getName());
        assertEquals("Neurology", updated.getSpecialization());
        assertEquals("0598000009", updated.getPhone());
        assertEquals(new BigDecimal("65.00"), updated.getConsultationFee());
    }

    @Test
    void deactivateDoctorMarksTheDoctorInactiveAndKeepsTheRecord() {
        Doctor doctor = sampleDoctor();
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));

        doctorService.deactivateDoctor(1L);

        assertFalse(doctor.isActive());
        verify(doctorRepository).save(doctor);
    }
}
