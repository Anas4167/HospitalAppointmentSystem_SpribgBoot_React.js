package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import com.example.HospitalAppointmentSystem.dto.appointment.AppointmentRequestDTO;
import com.example.HospitalAppointmentSystem.dto.appointment.AppointmentResponseDTO;
import com.example.HospitalAppointmentSystem.service.AppointmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;


    // GET ALL APPOINTMENTS
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public ResponseEntity<ApiResponse<List<AppointmentResponseDTO>>> getAll() {

        List<AppointmentResponseDTO> appointments =
                appointmentService.getAllAppointments();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Appointments retrieved successfully.",
                        appointments
                )
        );
    }


    // GET APPOINTMENT BY ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public ResponseEntity<ApiResponse<AppointmentResponseDTO>> getById(
            @PathVariable Long id) {

        AppointmentResponseDTO appointment =
                appointmentService.getAppointmentById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Appointment found successfully.",
                        appointment
                )
        );
    }


    // CREATE APPOINTMENT
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PATIENT')")
    public ResponseEntity<ApiResponse<AppointmentResponseDTO>> create(
            @Valid @RequestBody AppointmentRequestDTO dto) {

        AppointmentResponseDTO appointment =
                appointmentService.createAppointment(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        "Appointment created successfully.",
                        appointment
                ),
                HttpStatus.CREATED
        );
    }


    // UPDATE APPOINTMENT
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public ResponseEntity<ApiResponse<AppointmentResponseDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody AppointmentRequestDTO dto) {

        AppointmentResponseDTO appointment =
                appointmentService.updateAppointment(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Appointment updated successfully.",
                        appointment
                )
        );
    }


    // DELETE APPOINTMENT
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id) {

        appointmentService.deleteAppointment(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Appointment deleted successfully.",
                        null
                )
        );
    }
}