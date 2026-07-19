package com.example.HospitalAppointmentSystem.dto.doctor;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequestDTO {

    @NotBlank(message = "Doctor name is required")
    private String doctorName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is incorrect")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{7,15}$",
            message = "Phone number must contain only digits (7-15 numbers)"
    )
    private String phone;


    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @NotNull(message = "Consultation fee is required")
    @DecimalMin(
            value = "0.01",
            message = "Consultation fee must be greater than 0"
    )
    private BigDecimal consultationFee;

    @NotNull(message = "Available date is required.")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate availableDate;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    @NotNull(message = "Department is required")
    private Long departmentId;
}