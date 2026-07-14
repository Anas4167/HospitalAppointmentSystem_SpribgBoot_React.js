package com.example.HospitalAppointmentSystem.repository;

import com.example.HospitalAppointmentSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByEmail(String email);
}
