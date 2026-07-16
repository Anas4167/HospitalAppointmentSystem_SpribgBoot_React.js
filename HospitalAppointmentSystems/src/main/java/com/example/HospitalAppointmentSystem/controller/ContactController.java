package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import com.example.HospitalAppointmentSystem.dto.contact.ContactRequestDTO;
import com.example.HospitalAppointmentSystem.dto.contact.ContactResponseDTO;
import com.example.HospitalAppointmentSystem.service.ContactService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;


    // CREATE CONTACT
    @PostMapping
    public ResponseEntity<ApiResponse<ContactResponseDTO>> create(
            @Valid @RequestBody ContactRequestDTO dto) {

        ContactResponseDTO contact =
                contactService.createContact(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        "Contact created successfully.",
                        contact
                ),
                HttpStatus.CREATED
        );
    }


    // GET ALL CONTACTS
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<ContactResponseDTO>>> getAll() {

        List<ContactResponseDTO> contacts =
                contactService.getAllContacts();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Contacts retrieved successfully.",
                        contacts
                )
        );
    }


    // GET CONTACT BY ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ContactResponseDTO>> getById(
            @PathVariable Long id) {

        ContactResponseDTO contact =
                contactService.getContactById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Contact found successfully.",
                        contact
                )
        );
    }

    // DELETE CONTACT
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id) {

        contactService.deleteContact(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Contact deleted successfully.",
                        null
                )
        );
    }
}