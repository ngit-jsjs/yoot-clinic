package com.yoot.clinic.medicine.dto;

import com.yoot.clinic.common.Enum;
import lombok.Data;

@Data
public class ResponeMedicineServiceRequest {
    Long id;
    String code;
    String name;
    Double price;
    Enum.ServiceCategory category;
}
