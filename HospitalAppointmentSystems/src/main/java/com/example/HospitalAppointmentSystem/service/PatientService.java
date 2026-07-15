package com.example.HospitalAppointmentSystem.service;

import com.example.HospitalAppointmentSystem.dto.patient.PatientRequestDTO;
import com.example.HospitalAppointmentSystem.dto.patient.PatientResponseDTO;
import com.example.HospitalAppointmentSystem.entity.Patient;
import com.example.HospitalAppointmentSystem.exception.BadRequestException;
import com.example.HospitalAppointmentSystem.exception.ResourceNotFoundException;
import com.example.HospitalAppointmentSystem.repository.AppointmentRepository;
import com.example.HospitalAppointmentSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public PatientResponseDTO createPatient(PatientRequestDTO dto) {

        if (patientRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Patient email already exists.");
        }

        Patient patient = Patient.builder()
                .patientName(dto.getPatientName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .gender(dto.getGender())
                .dateOfBirth(dto.getDateOfBirth())
                .address(dto.getAddress())
                .build();

        patientRepository.save(patient);

        return mapToResponse(patient);
    }

    public List<PatientResponseDTO> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public PatientResponseDTO getPatientById(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found."));

        return mapToResponse(patient);
    }

    @Transactional
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO dto) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found."));

        if (!patient.getEmail().equals(dto.getEmail())
                && patientRepository.existsByEmail(dto.getEmail())) {

            throw new IllegalArgumentException("Patient email already exists.");
        }

        patient.setPatientName(dto.getPatientName());
        patient.setEmail(dto.getEmail());
        patient.setPhone(dto.getPhone());
        patient.setGender(dto.getGender());
        patient.setDateOfBirth(dto.getDateOfBirth());
        patient.setAddress(dto.getAddress());

        patientRepository.save(patient);

        return mapToResponse(patient);
    }

    @Transactional
    public void deletePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found."
                        )
                );


        if (appointmentRepository.existsByPatient(patient)) {

            throw new BadRequestException(
                    "Cannot delete patient because this patient has appointments."
            );
        }


        patientRepository.delete(patient);
    }

    private PatientResponseDTO mapToResponse(Patient patient) {

        return PatientResponseDTO.builder()
                .patientId(patient.getPatientId())
                .patientName(patient.getPatientName())
                .email(patient.getEmail())
                .phone(patient.getPhone())
                .gender(patient.getGender())
                .dateOfBirth(patient.getDateOfBirth())
                .address(patient.getAddress())
                .build();
    }
}