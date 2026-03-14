package com.yoot.clinic.medicine.services;
import com.yoot.clinic.common.Enum;
import com.yoot.clinic.medicine.dto.ResponeMedicineServiceRequest;
import com.yoot.clinic.medicine.entity.MedicalService;

import java.util.List;

public interface MedicalServiceUseCase {
    //định nghĩa các chức năng
    //xem full danh sách dới 200 ok, sort by code
    //lọc theo category, bên get gửi dữ liệu lọc, trả 200k
    //nhận dl code, trả 200ok, lỗi 404 kh tồn tại hoặc 50 er-med-001
   public List<ResponeMedicineServiceRequest> findAll();

    public List<ResponeMedicineServiceRequest> findByCategory(Enum.ServiceCategory category);

    public ResponeMedicineServiceRequest findByCode(String code);

}
