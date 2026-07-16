package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import com.example.HospitalAppointmentSystem.dto.department.DepartmentRequestDTO;
import com.example.HospitalAppointmentSystem.dto.department.DepartmentResponseDTO;
import com.example.HospitalAppointmentSystem.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService service;


    // GET ALL DEPARTMENTS
    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponseDTO>>> getAll() {

        List<DepartmentResponseDTO> departments =
                service.getAll();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Departments retrieved successfully.",
                        departments
                )
        );
    }


    // GET DEPARTMENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDTO>> getById(
            @PathVariable Long id) {

        DepartmentResponseDTO department =
                service.getById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Department found successfully.",
                        department
                )
        );
    }


    // CREATE DEPARTMENT
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentResponseDTO>> create(
            @Valid @RequestBody DepartmentRequestDTO dto) {

        DepartmentResponseDTO department =
                service.create(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        "Department created successfully.",
                        department
                ),
                HttpStatus.CREATED
        );
    }


    // UPDATE DEPARTMENT
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentResponseDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDTO dto) {

        DepartmentResponseDTO department =
                service.update(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Department updated successfully.",
                        department
                )
        );
    }


    // DELETE DEPARTMENT
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Department deleted successfully.",
                        null
                )
        );
    }
}