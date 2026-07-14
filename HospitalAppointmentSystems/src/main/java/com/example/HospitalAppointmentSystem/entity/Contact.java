package com.example.HospitalAppointmentSystem.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "contacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contact {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contactId;



    @Column(nullable = false, length = 100)
    private String name;



    @Column(nullable = false, length = 100)
    private String email;



    @Column(nullable = false, length = 200)
    private String address;



    @Column(nullable = false, length = 20)
    private String phoneNumber;



    @Column(nullable = false, length = 1000)
    private String question;



    @Column(nullable = false)
    private LocalDateTime createdDate;

}
