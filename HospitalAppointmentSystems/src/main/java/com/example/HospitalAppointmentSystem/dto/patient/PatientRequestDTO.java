package com.example.HospitalAppointmentSystem.dto.patient;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequestDTO {

    @NotBlank(message = "Patient name is required.")
    @Size(min = 3, max = 100, message = "Patient name must be between 3 and 100 characters.")
    private String patientName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Invalid email format.")
    private String email;

    @NotBlank(message = "Phone number is required.")
    @Pattern(
            regexp = "^[0-9]{7,15}$",
            message = "Phone number must contain 7 to 15 digits."
    )
    private String phone;

    @NotBlank(message = "Gender is required.")
    @Pattern(
            regexp = "^(Male|Female)$",
            message = "Gender must be either Male or Female."
    )
    private String gender;

    @NotNull(message = "Date of birth is required.")
    @Past(message = "Date of birth must be in the past.")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Address is required.")
    @Size(max = 255, message = "Address cannot exceed 255 characters.")
    private String address;
}