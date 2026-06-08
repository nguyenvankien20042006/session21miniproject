package com.example.miniproject.controller;

import com.example.miniproject.model.dto.request.AppointmentRequest;
import com.example.miniproject.model.dto.response.ApiDataResponse;
import com.example.miniproject.model.entity.Appointment;
import com.example.miniproject.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientController {
    private final AppointmentService appointmentService;

    // Đặt lịch khám
    @PostMapping("/appointments")
    public ResponseEntity<ApiDataResponse<Appointment>> bookAppointment(@RequestBody AppointmentRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Book appointment successfully",
                appointmentService.createAppointment(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    // Huỷ lịch khám
    @PatchMapping("/appointments/{id}/cancel")
    public ResponseEntity<ApiDataResponse<Appointment>> cancelAppointment(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cancel appointment successfully",
                appointmentService.updateStatusAppointment(id, "CANCELLED"),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // Xem lịch khám của bản thân
    @GetMapping("/me/appointments")
    public ResponseEntity<ApiDataResponse<List<Appointment>>> getMyAppointments() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list appointment successfully",
                appointmentService.findAppointmentByUserId(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
