package com.example.HospitalAppointmentSystem.dto.patient;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponseDTO {

    private Long patientId;

    private String patientName;

    private String email;

    private String phone;

    private String gender;

    private LocalDate dateOfBirth;

    private String address;
}
