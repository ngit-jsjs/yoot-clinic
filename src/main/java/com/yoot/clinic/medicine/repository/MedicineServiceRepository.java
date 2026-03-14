package com.yoot.clinic.medicine.repository;
import com.yoot.clinic.common.Enum;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.yoot.clinic.medicine.entity.MedicalService;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface MedicineServiceRepository extends JpaRepository<MedicalService, Long>{
    //trường hợp phải custom thêm
    //vd kiếm thêm keywỏd không có annotation sẵ
    //giúp clear hơn


    List<MedicalService> findByCategoryOrderByCodeAsc(Enum.ServiceCategory category);
    Optional<MedicalService> findByCode(String code);
}
