
package com.careflow.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careflow.entity.Appointment;
import com.careflow.entity.AppointmentStatus;


public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorId(Long doctorId);

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDate(LocalDate date);

    List<Appointment> findByStatus(AppointmentStatus status);


    List<Appointment> findByDoctorIdAndDateAndTimeAndStatusIn(
        Long doctorId,
        LocalDate date,
        LocalTime time,
        List<AppointmentStatus> statuses
);

}
