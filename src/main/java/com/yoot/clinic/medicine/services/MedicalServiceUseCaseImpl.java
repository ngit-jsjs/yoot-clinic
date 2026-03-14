package com.yoot.clinic.medicine.services;
import com.yoot.clinic.common.Enum;
import com.yoot.clinic.common.exception.ResourceNotFoundException;
import com.yoot.clinic.medicine.dto.ResponeMedicineServiceRequest;
import com.yoot.clinic.medicine.entity.MedicalService;

import com.yoot.clinic.medicine.mapper.MedicineServiceMapper;
import com.yoot.clinic.medicine.repository.MedicineServiceRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MedicalServiceUseCaseImpl implements MedicalServiceUseCase{
    private final MedicineServiceRepository medicineRepository;
    private final MedicineServiceMapper medicineMapper;

    /**
     * US-01
     * View all medicines
     */
    @Override
    public List<ResponeMedicineServiceRequest> findAll(){
        return medicineRepository
                .findAll()
                .stream()
                .map(medicineMapper::toResponse)
                .toList();
    }


    /**
     * US-02
     * Filter by category
     */
    @Override
    public List<ResponeMedicineServiceRequest> findByCategory(Enum.ServiceCategory category){
        return medicineRepository
                .findByCategoryOrderByCodeAsc(category)
                .stream()
                .map(medicineMapper::toResponse)
                .toList();
    }
    /**
     * US-03
     * Find by code
     */
    @Override
    public ResponeMedicineServiceRequest findByCode(String code) {

        if (code == null || code.isBlank() || code.length() > 50) {
            throw new IllegalArgumentException("ERR-REQ-001");
        }

        MedicalService medicine = medicineRepository
                .findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("ERR-MED-001"));

        return medicineMapper.toResponse(medicine);
    }
}
