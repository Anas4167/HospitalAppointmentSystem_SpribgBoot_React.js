package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import com.example.HospitalAppointmentSystem.dto.doctor.DoctorRequestDTO;
import com.example.HospitalAppointmentSystem.dto.doctor.DoctorResponseDTO;
import com.example.HospitalAppointmentSystem.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;


    // GET ALL DOCTORS
    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorResponseDTO>>> getAllDoctors() {

        List<DoctorResponseDTO> doctors = doctorService.getAllDoctors();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Doctors retrieved successfully.",
                        doctors
                )
        );
    }


    // GET DOCTOR BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> getDoctorById(
            @PathVariable Long id) {

        DoctorResponseDTO doctor = doctorService.getDoctorById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Doctor found successfully.",
                        doctor
                )
        );
    }


    // CREATE DOCTOR
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> createDoctor(
            @Valid @RequestBody DoctorRequestDTO dto) {

        DoctorResponseDTO doctor = doctorService.createDoctor(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        "Doctor created successfully.",
                        doctor
                ),
                HttpStatus.CREATED
        );
    }


    // UPDATE DOCTOR
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequestDTO dto) {

        DoctorResponseDTO doctor = doctorService.updateDoctor(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Doctor updated successfully.",
                        doctor
                )
        );
    }


    // DELETE DOCTOR
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteDoctor(
            @PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Doctor deleted successfully.",
                        null
                )
        );
    }
}