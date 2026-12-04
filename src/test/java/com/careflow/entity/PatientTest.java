package com.careflow.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class PatientTest {

    @Test
    void constructorSetsDetails() {
        Patient patient = new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");

        assertNull(patient.getId());
        assertEquals("Ahmad Saleh", patient.getName());
        assertEquals("400000001", patient.getNationalId());
        assertEquals("0599111111", patient.getPhone());
        assertEquals("A+", patient.getBloodType());
    }

    @Test
    void settersChangeTheDetails() {
        Patient patient = new Patient();

        patient.setName("Mona Hasan");
        patient.setNationalId("400000002");
        patient.setPhone("0599222222");
        patient.setBloodType("O-");

        assertEquals("Mona Hasan", patient.getName());
        assertEquals("400000002", patient.getNationalId());
        assertEquals("0599222222", patient.getPhone());
        assertEquals("O-", patient.getBloodType());
    }
}
