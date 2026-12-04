package com.careflow.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.careflow.entity.Appointment;
import com.careflow.entity.AppointmentStatus;
import com.careflow.entity.Doctor;
import com.careflow.entity.Patient;
import com.careflow.repository.AppointmentRepository;
import com.careflow.repository.DoctorRepository;
import com.careflow.repository.PatientRepository;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    private static final Long DOCTOR_ID = 1L;
    private static final Long PATIENT_ID = 2L;
    private static final LocalTime NINE_AM = LocalTime.of(9, 0);
    private static final List<AppointmentStatus> BLOCKING_STATUSES =
            List.of(AppointmentStatus.SCHEDULED, AppointmentStatus.IN_PROGRESS);

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    private Doctor doctor;
    private Patient patient;
    private LocalDate tomorrow;

    @BeforeEach
    void setUp() {
        doctor = new Doctor("Dr. Sara Ali", "Cardiology", "0599000001", new BigDecimal("50.00"));
        patient = new Patient("Ahmad Saleh", "400000001", "0599111111", "A+");
        tomorrow = LocalDate.now().plusDays(1);
    }

    private void doctorAndPatientExist() {
        when(doctorRepository.findById(DOCTOR_ID)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(PATIENT_ID)).thenReturn(Optional.of(patient));
    }

    @Test
    void bookAppointmentSavesAScheduledAppointment() {
        doctorAndPatientExist();
        when(appointmentRepository.findByDoctorIdAndDateAndTimeAndStatusIn(
                DOCTOR_ID, tomorrow, NINE_AM, BLOCKING_STATUSES)).thenReturn(List.of());
        when(appointmentRepository.save(any(Appointment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Appointment booked = appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, tomorrow, NINE_AM);

        assertSame(doctor, booked.getDoctor());
        assertSame(patient, booked.getPatient());
        assertEquals(tomorrow, booked.getDate());
        assertEquals(NINE_AM, booked.getTime());
        assertEquals(AppointmentStatus.SCHEDULED, booked.getStatus());
        verify(appointmentRepository).save(booked);
    }

    @Test
    void bookAppointmentFailsWhenTheDoctorDoesNotExist() {
        when(doctorRepository.findById(DOCTOR_ID)).thenReturn(Optional.empty());

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, tomorrow, NINE_AM));

        assertEquals("Doctor not found", error.getMessage());
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void bookAppointmentFailsWhenThePatientDoesNotExist() {
        when(doctorRepository.findById(DOCTOR_ID)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(PATIENT_ID)).thenReturn(Optional.empty());

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, tomorrow, NINE_AM));

        assertEquals("Patient not found", error.getMessage());
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void bookAppointmentFailsWhenTheDoctorIsNotActive() {
        doctor.setActive(false);
        doctorAndPatientExist();

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, tomorrow, NINE_AM));

        assertEquals("Doctor is not available for booking", error.getMessage());
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void bookAppointmentFailsForADateInThePast() {
        doctorAndPatientExist();
        LocalDate yesterday = LocalDate.now().minusDays(1);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, yesterday, NINE_AM));

        assertEquals("Cannot book an appointment in the past", error.getMessage());
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void bookAppointmentFailsWhenTheTimeIsAlreadyTaken() {
        doctorAndPatientExist();
        when(appointmentRepository.findByDoctorIdAndDateAndTimeAndStatusIn(
                DOCTOR_ID, tomorrow, NINE_AM, BLOCKING_STATUSES)).thenReturn(List.of(new Appointment()));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.bookAppointment(DOCTOR_ID, PATIENT_ID, tomorrow, NINE_AM));

        assertEquals("Doctor already has an appointment at this time", error.getMessage());
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void getAllAppointmentsReturnsEveryAppointment() {
        when(appointmentRepository.findAll()).thenReturn(List.of(new Appointment(), new Appointment()));

        assertEquals(2, appointmentService.getAllAppointments().size());
    }

    @Test
    void getPatientAppointmentsSearchesByPatient() {
        when(appointmentRepository.findByPatientId(PATIENT_ID)).thenReturn(List.of(new Appointment()));

        assertEquals(1, appointmentService.getPatientAppointments(PATIENT_ID).size());
    }

    @Test
    void getDoctorAppointmentsSearchesByDoctor() {
        when(appointmentRepository.findByDoctorId(DOCTOR_ID)).thenReturn(List.of(new Appointment()));

        assertEquals(1, appointmentService.getDoctorAppointments(DOCTOR_ID).size());
    }

    @Test
    void updateAppointmentStatusChangesTheStatusAndSaves() {
        Appointment appointment = new Appointment(doctor, patient, tomorrow, NINE_AM);
        when(appointmentRepository.findById(5L)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(appointment)).thenReturn(appointment);

        Appointment updated = appointmentService.updateAppointmentStatus(5L, AppointmentStatus.COMPLETED);

        assertEquals(AppointmentStatus.COMPLETED, updated.getStatus());
        verify(appointmentRepository).save(appointment);
    }

    @Test
    void updateAppointmentStatusFailsWhenTheAppointmentDoesNotExist() {
        when(appointmentRepository.findById(5L)).thenReturn(Optional.empty());

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> appointmentService.updateAppointmentStatus(5L, AppointmentStatus.CANCELLED));

        assertEquals("Appointment not found", error.getMessage());
    }
}
