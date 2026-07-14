package com.example.HospitalAppointmentSystem.service;


import com.example.HospitalAppointmentSystem.dto.contact.ContactRequestDTO;
import com.example.HospitalAppointmentSystem.dto.contact.ContactResponseDTO;
import com.example.HospitalAppointmentSystem.entity.Contact;
import com.example.HospitalAppointmentSystem.repository.ContactRepository;


import lombok.RequiredArgsConstructor;


import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;



@Service
@RequiredArgsConstructor
public class ContactService {



    private final ContactRepository contactRepository;





    // CREATE CONTACT MESSAGE

    public ContactResponseDTO createContact(
            ContactRequestDTO dto){



        Contact contact =
                Contact.builder()

                        .name(dto.getName())

                        .email(dto.getEmail())

                        .address(dto.getAddress())

                        .phoneNumber(dto.getPhoneNumber())

                        .question(dto.getQuestion())

                        .createdDate(
                                LocalDateTime.now()
                        )

                        .build();



        contactRepository.save(contact);



        return mapToResponse(contact);

    }





    // GET ALL CONTACTS

    public List<ContactResponseDTO> getAllContacts(){


        return contactRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }





    // GET BY ID

    public ContactResponseDTO getContactById(Long id){


        Contact contact =
                contactRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Contact not found"
                                ));


        return mapToResponse(contact);

    }





    // DELETE CONTACT

    public void deleteContact(Long id){


        Contact contact =
                contactRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Contact not found"
                                ));


        contactRepository.delete(contact);

    }





    private ContactResponseDTO mapToResponse(
            Contact contact){


        return ContactResponseDTO.builder()

                .contactId(
                        contact.getContactId()
                )

                .name(
                        contact.getName()
                )

                .email(
                        contact.getEmail()
                )

                .address(
                        contact.getAddress()
                )

                .phoneNumber(
                        contact.getPhoneNumber()
                )

                .question(
                        contact.getQuestion()
                )

                .createdDate(
                        contact.getCreatedDate()
                )

                .build();

    }

}
