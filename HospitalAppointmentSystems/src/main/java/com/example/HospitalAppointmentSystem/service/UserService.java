package com.example.HospitalAppointmentSystem.service;

import com.example.HospitalAppointmentSystem.dto.UserRequestDTO;
import com.example.HospitalAppointmentSystem.dto.UserResponseDTO;
import com.example.HospitalAppointmentSystem.entity.User;
import com.example.HospitalAppointmentSystem.exception.DuplicateResourceException;
import com.example.HospitalAppointmentSystem.exception.ResourceNotFoundException;
import com.example.HospitalAppointmentSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Create User
    public UserResponseDTO createUser(UserRequestDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        if (userRepository.existsByUserName(dto.getUserName())) {
            throw new DuplicateResourceException("Username already exists.");
        }

        User user = User.builder()
                .userName(dto.getUserName())
                .email(dto.getEmail())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .role(dto.getRole())
                .build();

        userRepository.save(user);

        return mapToResponse(user);
    }

    // Get All Users
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get User By Id
    @Transactional(readOnly = true)
    public UserResponseDTO getUserById(Integer id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        return mapToResponse(user);
    }

    // Update User
    public UserResponseDTO updateUser(Integer id, UserRequestDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        if (!user.getEmail().equals(dto.getEmail())
                && userRepository.existsByEmail(dto.getEmail())) {

            throw new DuplicateResourceException("Email already exists.");
        }

        if (!user.getUserName().equals(dto.getUserName())
                && userRepository.existsByUserName(dto.getUserName())) {

            throw new DuplicateResourceException("Username already exists.");
        }

        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        }

        userRepository.save(user);

        return mapToResponse(user);
    }

    // Delete User
    public void deleteUser(Integer id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        userRepository.delete(user);
    }

    // Entity -> DTO
    private UserResponseDTO mapToResponse(User user) {

        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}