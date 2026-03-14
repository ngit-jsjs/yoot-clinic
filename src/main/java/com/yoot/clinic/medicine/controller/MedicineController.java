package com.yoot.clinic.medicine.controller;
import com.yoot.clinic.medicine.entity.MedicalService;
import com.yoot.clinic.common.Enum;


import com.yoot.clinic.medicine.services.MedicalServiceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/medical-services")
@RequiredArgsConstructor
@Validated
public class MedicineController {
    private final MedicalServiceUseCase medicalusecase;

    @GetMapping
    public Object findServices(
            @RequestParam(name = "category", required = false) Enum.ServiceCategory category,
            @RequestParam(name = "code", required = false) String code
    ) {

        // US-03 Find by code
        if (code != null) {
            return medicalusecase.findByCode(code);
        }

        // US-02 Filter by category
        if (category != null) {
            return medicalusecase.findByCategory(category);
        }

        // US-01 View all
        return medicalusecase.findAll();
    }
}
