package com.example.HospitalAppointmentSystem.service;

import com.example.HospitalAppointmentSystem.dto.doctor.DoctorRequestDTO;
import com.example.HospitalAppointmentSystem.dto.doctor.DoctorResponseDTO;
import com.example.HospitalAppointmentSystem.entity.Department;
import com.example.HospitalAppointmentSystem.entity.Doctor;
import com.example.HospitalAppointmentSystem.exception.BadRequestException;
import com.example.HospitalAppointmentSystem.exception.DuplicateResourceException;
import com.example.HospitalAppointmentSystem.exception.ResourceNotFoundException;
import com.example.HospitalAppointmentSystem.repository.AppointmentRepository;
import com.example.HospitalAppointmentSystem.repository.DepartmentRepository;
import com.example.HospitalAppointmentSystem.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {


    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final AppointmentRepository appointmentRepository;



    @Transactional
    public DoctorResponseDTO createDoctor(DoctorRequestDTO dto) {


        if (dto.getStartTime().isAfter(dto.getEndTime())) {
            throw new BadRequestException(
                    "Start time cannot be after end time."
            );
        }


        if (doctorRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "Doctor email already exists."
            );
        }


        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found."
                        ));


        Doctor doctor = Doctor.builder()
                .doctorName(dto.getDoctorName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .gender(dto.getGender())
                .specialization(dto.getSpecialization())
                .consultationFee(dto.getConsultationFee())
                .availableDate(dto.getAvailableDate())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .department(department)
                .build();


        doctorRepository.save(doctor);

        return mapToResponse(doctor);
    }

    public List<DoctorResponseDTO> getAllDoctors() {


        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public DoctorResponseDTO getDoctorById(Long id) {


        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found."
                        )
                );


        return mapToResponse(doctor);
    }






    @Transactional
    public DoctorResponseDTO updateDoctor(
            Long id,
            DoctorRequestDTO dto) {


        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found."
                        )
                );
        // Validate working hours
        if (dto.getStartTime().isAfter(dto.getEndTime())) {

            throw new BadRequestException(
                    "Start time cannot be after end time."
            );
        }



        Department department = departmentRepository.findById(
                        dto.getDepartmentId()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found."
                        )
                );



        if (!doctor.getEmail().equals(dto.getEmail())
                && doctorRepository.existsByEmail(dto.getEmail())) {


            throw new DuplicateResourceException(
                    "Doctor email already exists."
            );
        }



        doctor.setDoctorName(dto.getDoctorName());
        doctor.setEmail(dto.getEmail());
        doctor.setPhone(dto.getPhone());
        doctor.setGender(dto.getGender());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setConsultationFee(dto.getConsultationFee());
        doctor.setAvailableDate(dto.getAvailableDate());
        doctor.setStartTime(dto.getStartTime());
        doctor.setEndTime(dto.getEndTime());
        doctor.setDepartment(department);



        doctorRepository.save(doctor);


        return mapToResponse(doctor);
    }



    @Transactional
    public void deleteDoctor(Long id) {


        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found."
                        )
                );



        if (appointmentRepository.existsByDoctor(doctor)) {


            throw new BadRequestException(
                    "Cannot delete doctor because this doctor has appointments."
            );
        }



        doctorRepository.delete(doctor);
    }

    private DoctorResponseDTO mapToResponse(Doctor doctor) {


        return DoctorResponseDTO.builder()
                .doctorId(doctor.getDoctorId())
                .doctorName(doctor.getDoctorName())
                .email(doctor.getEmail())
                .phone(doctor.getPhone())
                .gender(doctor.getGender())
                .specialization(doctor.getSpecialization())
                .consultationFee(doctor.getConsultationFee())
                .availableDate(doctor.getAvailableDate())
                .startTime(doctor.getStartTime())
                .endTime(doctor.getEndTime())
                .departmentId(
                        doctor.getDepartment().getDepartmentId()
                )
                .departmentName(
                        doctor.getDepartment().getDepartmentName()
                )
                .build();
    }

}