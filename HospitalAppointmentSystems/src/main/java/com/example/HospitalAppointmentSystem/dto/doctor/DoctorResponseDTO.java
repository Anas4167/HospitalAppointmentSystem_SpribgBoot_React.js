package com.example.HospitalAppointmentSystem.dto.doctor;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponseDTO {

    private Long doctorId;

    private String doctorName;

    private String email;

    private String phone;

    private String gender;

    private String specialization;

    private BigDecimal consultationFee;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate availableDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private Long departmentId;

    private String departmentName;
}
