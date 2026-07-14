package com.example.HospitalAppointmentSystem.dto.contact;


import jakarta.validation.constraints.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContactRequestDTO {


    @NotBlank
    @Size(max = 100)
    private String name;



    @NotBlank
    @Email
    @Size(max = 100)
    private String email;



    @NotBlank
    @Size(max = 200)
    private String address;



    @NotBlank
    @Size(max = 20)
    private String phoneNumber;



    @NotBlank
    @Size(max = 1000)
    private String question;

}