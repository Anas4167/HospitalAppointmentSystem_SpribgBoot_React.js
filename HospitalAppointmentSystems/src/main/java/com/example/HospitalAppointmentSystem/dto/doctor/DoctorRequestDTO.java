package com.example.HospitalAppointmentSystem.dto.doctor;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequestDTO {

    @NotBlank
    private String doctorName;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String phone;

    @NotBlank
    private String gender;

    @NotBlank
    private String specialization;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal consultationFee;

    @NotBlank
    private String availableDay;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    @NotNull
    private Long departmentId;
}