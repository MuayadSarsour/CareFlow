package com.careflow.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.careflow.entity.Patient;
import com.careflow.repository.PatientRepository;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    private Patient samplePatient() {
        return new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");
    }

    @Test
    void addPatientSavesThePatient() {
        Patient patient = samplePatient();
        when(patientRepository.save(patient)).thenReturn(patient);

        assertSame(patient, patientService.addPatient(patient));
        verify(patientRepository).save(patient);
    }

    @Test
    void getAllPatientsReturnsEveryPatient() {
        when(patientRepository.findAll()).thenReturn(List.of(samplePatient(), samplePatient()));

        assertEquals(2, patientService.getAllPatients().size());
    }

    @Test
    void getPatientByIdReturnsThePatient() {
        Patient patient = samplePatient();
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        assertSame(patient, patientService.getPatientById(1L));
    }

    @Test
    void getPatientByIdFailsWhenThePatientDoesNotExist() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException error =
                assertThrows(IllegalArgumentException.class, () -> patientService.getPatientById(99L));
        assertEquals("Patient not found", error.getMessage());
    }

    @Test
    void updatePatientCopiesTheNewDetailsAndSaves() {
        Patient existing = samplePatient();
        Patient changes = new Patient("Ahmad Saleh Odeh", "400000009", "0598111111", "B+");
        when(patientRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(patientRepository.save(existing)).thenReturn(existing);

        Patient updated = patientService.updatePatient(1L, changes);

        assertSame(existing, updated);
        assertEquals("Ahmad Saleh Odeh", updated.getName());
        assertEquals("400000009", updated.getNationalId());
        assertEquals("0598111111", updated.getPhone());
        assertEquals("B+", updated.getBloodType());
    }

    @Test
    void deletePatientDeletesTheRecord() {
        Patient patient = samplePatient();
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        patientService.deletePatient(1L);

        verify(patientRepository).delete(patient);
    }
}
