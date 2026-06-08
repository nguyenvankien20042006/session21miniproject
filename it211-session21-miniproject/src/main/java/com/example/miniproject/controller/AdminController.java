package com.example.miniproject.controller;

import com.example.miniproject.model.dto.request.DoctorRequest;
import com.example.miniproject.model.dto.request.MedicineRequest;
import com.example.miniproject.model.dto.response.ApiDataResponse;
import com.example.miniproject.model.entity.Doctor;
import com.example.miniproject.model.entity.Medicine;
import com.example.miniproject.service.DoctorService;
import com.example.miniproject.service.MedicineService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final DoctorService doctorService;
    private final MedicineService medicineService;

    public AdminController(DoctorService doctorService, MedicineService medicineService) {
        this.doctorService = doctorService;
        this.medicineService = medicineService;
    }

    // Thêm bác sĩ
    public ResponseEntity<ApiDataResponse<Doctor>> createDoctor(@RequestBody DoctorRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create doctor successfully",
                doctorService.createDoctor(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    // Thêm thuốc
    public ResponseEntity<ApiDataResponse<Medicine>> createMedicine(@RequestBody MedicineRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create medicine successfully",
                medicineService.createMedicine(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    // Xem danh sách bác sĩ
    public ResponseEntity<ApiDataResponse<Page<Doctor>>> getListDoctor(
            @RequestParam(value = "currentPage", defaultValue = "1") Integer currentPage,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list doctor successfully",
                doctorService.getAllDoctor(currentPage, pageSize),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
