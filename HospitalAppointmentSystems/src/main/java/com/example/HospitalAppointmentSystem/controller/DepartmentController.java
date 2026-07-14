package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.department.DepartmentRequestDTO;
import com.example.HospitalAppointmentSystem.dto.department.DepartmentResponseDTO;
import com.example.HospitalAppointmentSystem.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService service;
    @GetMapping
    public List<DepartmentResponseDTO> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public DepartmentResponseDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public DepartmentResponseDTO create(
            @Valid @RequestBody DepartmentRequestDTO dto){
        return service.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public DepartmentResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
