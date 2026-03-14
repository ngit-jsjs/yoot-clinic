package com.yoot.clinic.medicine.dto;
import com.yoot.clinic.common.Enum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateMedicineServiceRequest {
    @NotBlank
    @Size(max = 50)
    private String code;

    @NotBlank
    private String name;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    private Enum.ServiceCategory category;

    private Boolean isActive = true;
}
