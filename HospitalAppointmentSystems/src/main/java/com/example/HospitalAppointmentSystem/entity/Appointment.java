package com.example.HospitalAppointmentSystem.entity;


import com.example.HospitalAppointmentSystem.enums.AppointmentStatus;
import com.example.HospitalAppointmentSystem.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;



@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;



    @Column(nullable = false)
    private LocalDateTime appointmentDate;



    @Column(length = 255)
    private String reason;



    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal paymentFee;



    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;



    @Column(nullable = false)
    private LocalDateTime createdDate;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "patient_id",
            nullable = false
    )
    private Patient patient;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "doctor_id",
            nullable = false
    )
    private Doctor doctor;


}
