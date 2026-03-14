package com.yoot.clinic.medicine.entity;

import com.yoot.clinic.common.Enum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * MedicalService JPA entity.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicalService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;


    @Column(name = "name", nullable = false)
    private String name;


    @Column(name = "price", nullable = false)
    private Double price;


    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private Enum.ServiceCategory category;


    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean isActive = true;


}
