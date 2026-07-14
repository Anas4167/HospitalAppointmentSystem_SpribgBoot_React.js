package com.example.HospitalAppointmentSystem.repository;


import com.example.HospitalAppointmentSystem.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContactRepository
        extends JpaRepository<Contact, Long> {


}
