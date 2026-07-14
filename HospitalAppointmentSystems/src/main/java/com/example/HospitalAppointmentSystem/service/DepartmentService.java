package com.example.HospitalAppointmentSystem.service;

import com.example.HospitalAppointmentSystem.dto.department.DepartmentRequestDTO;
import com.example.HospitalAppointmentSystem.dto.department.DepartmentResponseDTO;
import com.example.HospitalAppointmentSystem.entity.Department;
import com.example.HospitalAppointmentSystem.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repository;

    @Transactional
    public DepartmentResponseDTO create(DepartmentRequestDTO dto) {

        if (repository.existsByDepartmentName(dto.getDepartmentName())) {
            throw new IllegalArgumentException("Department already exists.");
        }

        Department department = Department.builder()
                .departmentName(dto.getDepartmentName())
                .description(dto.getDescription())
                .build();

        repository.save(department);

        return mapToResponse(department);
    }

    public List<DepartmentResponseDTO> getAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public DepartmentResponseDTO getById(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found."));

        return mapToResponse(department);
    }

    @Transactional
    public DepartmentResponseDTO update(Long id, DepartmentRequestDTO dto) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found."));

        if (!department.getDepartmentName().equals(dto.getDepartmentName())
                && repository.existsByDepartmentName(dto.getDepartmentName())) {

            throw new IllegalArgumentException("Department name already exists.");
        }

        department.setDepartmentName(dto.getDepartmentName());
        department.setDescription(dto.getDescription());

        repository.save(department);

        return mapToResponse(department);
    }

    @Transactional
    public void delete(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found."));

        repository.delete(department);
    }

    private DepartmentResponseDTO mapToResponse(Department department) {

        return DepartmentResponseDTO.builder()
                .departmentId(department.getDepartmentId())
                .departmentName(department.getDepartmentName())
                .description(department.getDescription())
                .build();
    }
}