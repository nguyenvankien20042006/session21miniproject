package com.example.miniproject.controller;

import com.example.miniproject.model.dto.response.ApiDataResponse;
import com.example.miniproject.model.entity.Appointment;
import com.example.miniproject.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
public class DoctorController {
    private final AppointmentService appointmentService;

    // Lấy lịch khám của bản thân
    @GetMapping("/me/appointments")
    public ResponseEntity<ApiDataResponse<List<Appointment>>> getAppointments() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list appointment successfully",
                appointmentService.findAppointmentByUserId(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // Hoàn thành lịch khám
    @PatchMapping("/appointments/{id}/completed")
    public ResponseEntity<ApiDataResponse<Appointment>> completedAppointment(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Completed appointment successfully",
                appointmentService.updateStatusAppointment(id, "COMPLETED"),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
