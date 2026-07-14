package com.example.HospitalAppointmentSystem.controller;


import com.example.HospitalAppointmentSystem.dto.contact.ContactRequestDTO;
import com.example.HospitalAppointmentSystem.dto.contact.ContactResponseDTO;
import com.example.HospitalAppointmentSystem.service.ContactService;


import jakarta.validation.Valid;


import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    // PUBLIC CONTACT FORM

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactResponseDTO create(
            @Valid @RequestBody ContactRequestDTO dto){


        return contactService.createContact(dto);

    }

    // ADMIN VIEW ALL MESSAGES

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<ContactResponseDTO> getAll(){


        return contactService.getAllContacts();

    }

    // ADMIN VIEW ONE MESSAGE

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ContactResponseDTO getById(
            @PathVariable Long id){


        return contactService.getContactById(id);

    }

    // ADMIN DELETE MESSAGE

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(
            @PathVariable Long id){


        contactService.deleteContact(id);

    }

}
