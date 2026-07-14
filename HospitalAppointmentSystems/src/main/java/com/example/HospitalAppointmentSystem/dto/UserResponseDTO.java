package com.example.HospitalAppointmentSystem.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private Integer userId;

    private String userName;

    private String email;

    private String role;

}