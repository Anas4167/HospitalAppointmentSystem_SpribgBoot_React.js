package com.example.HospitalAppointmentSystem.repository;

import com.example.HospitalAppointmentSystem.entity.Appointment;
import com.example.HospitalAppointmentSystem.entity.Doctor;
import com.example.HospitalAppointmentSystem.entity.Patient;
import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientPatientId(Long patientId);

    List<Appointment> findByDoctorDoctorId(Long doctorId);

    List<Appointment> findByStatus(AppointmentStatus status);

    // Check if a doctor already has an appointment at a specific date and time
    boolean existsByDoctorDoctorIdAndAppointmentDate(
            Long doctorId,
            LocalDateTime appointmentDate
    );

    // Used during update (ignores the current appointment)
    boolean existsByDoctorDoctorIdAndAppointmentDateAndAppointmentIdNot(
            Long doctorId,
            LocalDateTime appointmentDate,
            Long appointmentId
    );

    boolean existsByPatient(Patient patient);
    boolean existsByDoctor(Doctor doctor);

}