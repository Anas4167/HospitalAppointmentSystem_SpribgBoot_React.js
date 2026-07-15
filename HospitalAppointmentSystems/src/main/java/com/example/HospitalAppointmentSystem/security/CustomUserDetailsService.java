package com.example.HospitalAppointmentSystem.security;

import com.example.HospitalAppointmentSystem.entity.User;
import com.example.HospitalAppointmentSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        System.out.println("======================================");
        System.out.println("Email: " + user.getEmail());
        System.out.println("Role from Database: " + user.getRole());

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .roles(user.getRole())
                .build();

        System.out.println("Authorities: " + userDetails.getAuthorities());
        System.out.println("======================================");

        return userDetails;
    }
}