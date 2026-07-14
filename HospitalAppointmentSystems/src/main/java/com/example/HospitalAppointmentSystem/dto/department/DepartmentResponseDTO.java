package com.example.HospitalAppointmentSystem.dto.department;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentResponseDTO {

    private Long departmentId;

    private String departmentName;

    private String description;
}
