package com.example.HospitalAppointmentSystem.controller;


import com.example.HospitalAppointmentSystem.dto.appointment.*;
import com.example.HospitalAppointmentSystem.service.AppointmentService;


import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    // ADMIN + DOCTOR VIEW ALL
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<AppointmentResponseDTO> getAll(){


        return appointmentService
                .getAllAppointments();

    }

    @GetMapping("/{id}")
    public AppointmentResponseDTO getById(
            @PathVariable Long id){


        return appointmentService
                .getAppointmentById(id);

    }

    // PATIENT BOOK APPOINTMENT
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PATIENT')")
    public AppointmentResponseDTO create(
            @Valid @RequestBody AppointmentRequestDTO dto){


        return appointmentService
                .createAppointment(dto);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public AppointmentResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody AppointmentRequestDTO dto){


        return appointmentService
                .updateAppointment(id,dto);

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(
            @PathVariable Long id){


        appointmentService
                .deleteAppointment(id);

    }

}
