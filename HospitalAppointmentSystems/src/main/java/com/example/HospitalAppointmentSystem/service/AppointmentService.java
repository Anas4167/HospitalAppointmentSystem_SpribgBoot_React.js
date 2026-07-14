package com.example.HospitalAppointmentSystem.service;

import com.example.HospitalAppointmentSystem.dto.appointment.AppointmentRequestDTO;
import com.example.HospitalAppointmentSystem.dto.appointment.AppointmentResponseDTO;
import com.example.HospitalAppointmentSystem.entity.Appointment;
import com.example.HospitalAppointmentSystem.entity.Doctor;
import com.example.HospitalAppointmentSystem.entity.Patient;
import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import com.example.HospitalAppointmentSystem.enums.PaymentStatus;
import com.example.HospitalAppointmentSystem.repository.AppointmentRepository;
import com.example.HospitalAppointmentSystem.repository.DoctorRepository;
import com.example.HospitalAppointmentSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO dto) {

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found."));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found."));

        if (dto.getPaymentFee().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Payment fee cannot be negative.");
        }

        boolean alreadyBooked =
                appointmentRepository.existsByDoctorDoctorIdAndAppointmentDate(
                        doctor.getDoctorId(),
                        dto.getAppointmentDate()
                );

        if (alreadyBooked) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment at this time."
            );
        }

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDate(dto.getAppointmentDate())
                .reason(dto.getReason())
                .paymentFee(dto.getPaymentFee())
                .paymentStatus(
                        dto.getPaymentStatus() == null
                                ? PaymentStatus.Pending
                                : dto.getPaymentStatus()
                )
                .status(
                        dto.getStatus() == null
                                ? AppointmentStatus.Pending
                                : dto.getStatus()
                )
                .createdDate(LocalDateTime.now())
                .build();

        appointmentRepository.save(appointment);

        return mapToResponse(appointment);
    }

    public List<AppointmentResponseDTO> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public AppointmentResponseDTO getAppointmentById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Appointment not found."));

        return mapToResponse(appointment);
    }

    @Transactional
    public AppointmentResponseDTO updateAppointment(Long id,
                                                    AppointmentRequestDTO dto) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Appointment not found."));

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found."));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found."));

        if (dto.getPaymentFee().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Payment fee cannot be negative.");
        }

        boolean alreadyBooked =
                appointmentRepository
                        .existsByDoctorDoctorIdAndAppointmentDateAndAppointmentIdNot(
                                doctor.getDoctorId(),
                                dto.getAppointmentDate(),
                                id
                        );

        if (alreadyBooked) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment at this time."
            );
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setReason(dto.getReason());
        appointment.setPaymentFee(dto.getPaymentFee());

        if (dto.getPaymentStatus() != null) {
            appointment.setPaymentStatus(dto.getPaymentStatus());
        }

        if (dto.getStatus() != null) {
            appointment.setStatus(dto.getStatus());
        }

        appointmentRepository.save(appointment);

        return mapToResponse(appointment);
    }

    @Transactional
    public void deleteAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Appointment not found."));

        appointmentRepository.delete(appointment);
    }

    private AppointmentResponseDTO mapToResponse(Appointment appointment) {

        return AppointmentResponseDTO.builder()
                .appointmentId(appointment.getAppointmentId())
                .appointmentDate(appointment.getAppointmentDate())
                .reason(appointment.getReason())
                .paymentFee(appointment.getPaymentFee())
                .paymentStatus(appointment.getPaymentStatus())
                .status(appointment.getStatus())
                .createdDate(appointment.getCreatedDate())
                .patientId(appointment.getPatient().getPatientId())
                .patientName(appointment.getPatient().getPatientName())
                .doctorId(appointment.getDoctor().getDoctorId())
                .doctorName(appointment.getDoctor().getDoctorName())
                .specialization(appointment.getDoctor().getSpecialization())
                .departmentName(appointment.getDoctor().getDepartment().getDepartmentName())
                .build();
    }
}