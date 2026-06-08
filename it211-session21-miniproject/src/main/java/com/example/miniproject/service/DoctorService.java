package com.example.miniproject.service;

import com.example.miniproject.exception.NotFoundException;
import com.example.miniproject.model.dto.request.DoctorRequest;
import com.example.miniproject.model.entity.Doctor;
import com.example.miniproject.model.entity.Role;
import com.example.miniproject.model.entity.User;
import com.example.miniproject.repository.DoctorRepository;
import com.example.miniproject.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Doctor createDoctor(DoctorRequest request) {
        User user = userRepository.save(
                User.builder()
                        .email(request.getEmail())
                        .password(passwordEncoder.encode(request.getPassword()))
                        .roles(Set.of(Role.builder().id(2L).build()))
                        .enabled(true)
                        .build()
        );

        return doctorRepository.save(
                Doctor.builder()
                        .user(user)
                        .speciality(request.getSpeciality())
                        .phone(request.getPhone())
                        .experienceYears(request.getExperienceYears())
                        .build()
        );
    }

    public Page<Doctor> getAllDoctor(Integer currentPage, Integer pageSize) {
        Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
        return doctorRepository.findAll(pageable);
    }

    Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
    }
}
