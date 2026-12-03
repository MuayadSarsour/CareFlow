
package com.careflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careflow.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByNameContainingIgnoreCase(String name);

    List<Doctor> findBySpecializationContainingIgnoreCase(String specialization);

    List<Doctor> findByActiveTrue();
}
