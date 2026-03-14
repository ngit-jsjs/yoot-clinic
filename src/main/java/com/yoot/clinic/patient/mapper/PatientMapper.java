package com.yoot.clinic.patient.mapper;

import com.yoot.clinic.patient.dto.PatientResponse;
import com.yoot.clinic.patient.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
//mapper cái dữ liệu mới tự động tạo vào hệ thống spring
//dùng để tự động tạo code chuyển đổi giữa các object,
// thường là giữa DTO và Entity trong project Spring Boot.
//đánh dấu map struct, tự động sinh class implement map dữ liệu
public interface PatientMapper {

    PatientResponse toResponse(Patient patient);
}
