package com.example.HospitalAppointmentSystem.dto.contact;


import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactResponseDTO {


    private Long contactId;


    private String name;


    private String email;


    private String address;


    private String phoneNumber;


    private String question;


    private LocalDateTime createdDate;

}
