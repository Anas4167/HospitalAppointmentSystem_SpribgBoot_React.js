package com.example.HospitalAppointmentSystem.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;

    private String userName;

    private String email;

    private String role;

}