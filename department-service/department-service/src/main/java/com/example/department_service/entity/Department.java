package com.example.department_service.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(
        name = "departments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_department_code",
                        columnNames = "department_code"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "department_code",
            nullable = false,
            unique = true,
            length = 20
    )
    private String departmentCode;

    @Column(
            nullable = false,
            length = 100
    )
    private String name;

    @Column(
            nullable = false,
            length = 100
    )
    private String location;

    @Column(
            name = "manager_name",
            nullable = false,
            length = 100
    )
    private String managerName;
}