package com.example.HospitalAppointmentSystem.dto.appointment;


import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import com.example.HospitalAppointmentSystem.enums.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequestDTO {



    @NotNull
    private Long patientId;



    @NotNull
    private Long doctorId;



    @NotNull
    private LocalDateTime appointmentDate;



    private String reason;



    @NotNull
    private BigDecimal paymentFee;



    private PaymentStatus paymentStatus;


    private AppointmentStatus status;

}
