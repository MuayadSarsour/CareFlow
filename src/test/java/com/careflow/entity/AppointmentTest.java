package com.careflow.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

class AppointmentTest {

    private final Doctor doctor = new Doctor("Dr. Sara Ali", "Cardiology", "0599000001", new BigDecimal("50.00"));
    private final Patient patient = new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");

    @Test
    void newAppointmentIsScheduled() {
        LocalDate date = LocalDate.of(2026, 12, 20);
        LocalTime time = LocalTime.of(9, 30);

        Appointment appointment = new Appointment(doctor, patient, date, time);

        assertNull(appointment.getId());
        assertSame(doctor, appointment.getDoctor());
        assertSame(patient, appointment.getPatient());
        assertEquals(date, appointment.getDate());
        assertEquals(time, appointment.getTime());
        assertEquals(AppointmentStatus.SCHEDULED, appointment.getStatus());
    }

    @Test
    void emptyAppointmentIsAlsoScheduled() {
        assertEquals(AppointmentStatus.SCHEDULED, new Appointment().getStatus());
    }

    @Test
    void settersChangeTheDetails() {
        Appointment appointment = new Appointment();
        LocalDate date = LocalDate.of(2026, 12, 21);
        LocalTime time = LocalTime.of(11, 0);

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setDate(date);
        appointment.setTime(time);
        appointment.setStatus(AppointmentStatus.COMPLETED);

        assertSame(doctor, appointment.getDoctor());
        assertSame(patient, appointment.getPatient());
        assertEquals(date, appointment.getDate());
        assertEquals(time, appointment.getTime());
        assertEquals(AppointmentStatus.COMPLETED, appointment.getStatus());
    }
}
