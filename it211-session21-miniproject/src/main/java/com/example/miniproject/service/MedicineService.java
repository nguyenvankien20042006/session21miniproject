package com.example.miniproject.service;

import com.example.miniproject.model.dto.request.MedicineRequest;
import com.example.miniproject.model.entity.Medicine;
import com.example.miniproject.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicineService {
    private final MedicineRepository medicineRepository;

    public Medicine createMedicine(MedicineRequest request) {
        return medicineRepository.save(
                Medicine.builder()
                        .name(request.getName())
                        .description(request.getDescription())
                        .price(request.getPrice())
                        .stock(request.getStock())
                        .build()
        );
    }

    public Page<Medicine> getAllMedicine(Integer currentPage, Integer pageSize) {
        Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
        return medicineRepository.findAll(pageable);
    }
}
