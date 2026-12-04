package com.careflow.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class DoctorTest {

    @Test
    void constructorSetsDetailsAndNewDoctorIsActive() {
        Doctor doctor = new Doctor("Dr. Sara Ali", "Cardiology", "0599000001", new BigDecimal("50.00"));

        assertNull(doctor.getId());
        assertEquals("Dr. Sara Ali", doctor.getName());
        assertEquals("Cardiology", doctor.getSpecialization());
        assertEquals("0599000001", doctor.getPhone());
        assertEquals(new BigDecimal("50.00"), doctor.getConsultationFee());
        assertTrue(doctor.isActive());
    }

    @Test
    void settersChangeTheDetails() {
        Doctor doctor = new Doctor();

        doctor.setName("Dr. Omar Khaled");
        doctor.setSpecialization("Pediatrics");
        doctor.setPhone("0599000002");
        doctor.setConsultationFee(new BigDecimal("40.00"));
        doctor.setActive(false);

        assertEquals("Dr. Omar Khaled", doctor.getName());
        assertEquals("Pediatrics", doctor.getSpecialization());
        assertEquals("0599000002", doctor.getPhone());
        assertEquals(new BigDecimal("40.00"), doctor.getConsultationFee());
        assertFalse(doctor.isActive());
    }
}
