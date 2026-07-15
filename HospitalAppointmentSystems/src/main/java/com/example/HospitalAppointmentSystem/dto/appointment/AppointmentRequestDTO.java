package com.example.HospitalAppointmentSystem.dto.appointment;

import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import com.example.HospitalAppointmentSystem.enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequestDTO {

    @NotNull(message = "Patient is required")
    private Long patientId;

    @NotNull(message = "Doctor is required")
    private Long doctorId;

    @NotNull(message = "Appointment date is required")
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime appointmentDate;

    @Size(max = 500, message = "Reason cannot exceed 500 characters")
    private String reason;

    @NotNull(message = "Payment fee is required")
    @DecimalMin(
            value = "0.01",
            inclusive = true,
            message = "Payment fee must be greater than 0"
    )
    private BigDecimal paymentFee;

    private PaymentStatus paymentStatus;

    private AppointmentStatus status;
}