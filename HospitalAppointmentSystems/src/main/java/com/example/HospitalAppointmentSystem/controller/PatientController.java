package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import com.example.HospitalAppointmentSystem.dto.patient.PatientRequestDTO;
import com.example.HospitalAppointmentSystem.dto.patient.PatientResponseDTO;
import com.example.HospitalAppointmentSystem.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;


    // GET ALL PATIENTS
    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientResponseDTO>>> getAllPatients() {

        List<PatientResponseDTO> patients = patientService.getAllPatients();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Patients retrieved successfully.",
                        patients
                )
        );
    }


    // GET PATIENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> getPatientById(
            @PathVariable Long id) {

        PatientResponseDTO patient = patientService.getPatientById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Patient found successfully.",
                        patient
                )
        );
    }


    // CREATE PATIENT
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> createPatient(
            @Valid @RequestBody PatientRequestDTO dto) {

        PatientResponseDTO patient = patientService.createPatient(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        "Patient created successfully.",
                        patient
                ),
                HttpStatus.CREATED
        );
    }


    // UPDATE PATIENT
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequestDTO dto) {

        PatientResponseDTO patient = patientService.updatePatient(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Patient updated successfully.",
                        patient
                )
        );
    }


    // DELETE PATIENT
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deletePatient(
            @PathVariable Long id) {

        patientService.deletePatient(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Patient deleted successfully.",
                        null
                )
        );
    }
}