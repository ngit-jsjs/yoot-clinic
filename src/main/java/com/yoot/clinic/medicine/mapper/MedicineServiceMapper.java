package com.yoot.clinic.medicine.mapper;

import com.yoot.clinic.medicine.dto.ResponeMedicineServiceRequest;
import com.yoot.clinic.medicine.entity.MedicalService;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MedicineServiceMapper {

    ResponeMedicineServiceRequest toResponse(MedicalService entity);

}
