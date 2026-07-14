package com.example.HospitalAppointmentSystem.dto.appointment;


import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import com.example.HospitalAppointmentSystem.enums.PaymentStatus;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponseDTO {



    private Long appointmentId;



    private LocalDateTime appointmentDate;



    private String reason;



    private BigDecimal paymentFee;



    private PaymentStatus paymentStatus;


    private AppointmentStatus status;



    private LocalDateTime createdDate;



    private Long patientId;



    private String patientName;



    private Long doctorId;



    private String doctorName;



    private String specialization;



    private String departmentName;

}
