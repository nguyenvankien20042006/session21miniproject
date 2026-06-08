package com.example.miniproject.service;

import com.example.miniproject.exception.NotFoundException;
import com.example.miniproject.model.dto.request.AppointmentRequest;
import com.example.miniproject.model.entity.Appointment;
import com.example.miniproject.model.entity.Doctor;
import com.example.miniproject.model.entity.Patient;
import com.example.miniproject.repository.AppointmentRepository;
import com.example.miniproject.repository.PatientRepository;
import com.example.miniproject.security.principal.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorService doctorService;

    public List<Appointment> findAppointmentByUserId() {
        // Lấy id của bản thân
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication();
        return appointmentRepository.findByUserId(userPrincipal.getUser().getId());
    }

    public Appointment createAppointment(AppointmentRequest request) {
        // Lấy người dùng hiện tại
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication();
        Patient patient = patientRepository.findByUser(userPrincipal.getUser());
        Doctor doctor = doctorService.findById(request.getDoctorId());
        Appointment appointment = Appointment.builder().doctor(doctor).patient(patient).status("PENDING").note(request.getNote()).build();
        return appointmentRepository.save(appointment);
    }

    Appointment findById(Long id) {
        return appointmentRepository.findById(id).orElseThrow(() -> new NotFoundException("Lịch khám không tồn tại"));
    }

    public Appointment updateStatusAppointment(Long id, String status) {
        Appointment appointment = findById(id);
        appointment.setStatus(status);
        return appointmentRepository.save(appointment);
    }
}
