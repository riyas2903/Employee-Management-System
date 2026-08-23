package com.demo.employee_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(
        name = "employees",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_employee_email",
                        columnNames = "email"
                ),
                @UniqueConstraint(
                        name = "uk_employee_code",
                        columnNames = "employee_code"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "employee_code",
            nullable = false,
            unique = true,
            length = 20
    )
    private String employeeCode;

    @Column(
            name = "first_name",
            nullable = false,
            length = 50
    )
    @NotBlank
    private String firstName;

    @Column(
            name = "last_name",
            nullable = false,
            length = 50
    )
    @NotBlank
    private String lastName;

    @Column(
            nullable = false,
            unique = true,
            length = 100
    )
    @Email
    private String email;

    @Column(
            name = "phone_number",
            nullable = false,
            length = 15
    )

    private String phoneNumber;

    @Column(
            nullable = false,
            length = 100
    )
    private String designation;

    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    @Positive
    private BigDecimal salary;

    @Column(
            name = "department_id",
            nullable = false
    )
    private Long departmentId;

    @Column(
            name = "joining_date",
            nullable = false
    )
    private LocalDate joiningDate;
}
