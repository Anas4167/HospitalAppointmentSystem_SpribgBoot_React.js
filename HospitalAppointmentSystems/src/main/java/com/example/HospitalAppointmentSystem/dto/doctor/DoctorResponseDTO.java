package com.example.HospitalAppointmentSystem.dto.doctor;

import lombok.*;

import java.math.BigDecimal;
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

    private String availableDay;

    private LocalTime startTime;

    private LocalTime endTime;

    private Long departmentId;

    private String departmentName;
}
