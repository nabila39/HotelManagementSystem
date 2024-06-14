package com.example.HotelManagementSystem.entity;

import com.example.HotelManagementSystem.DTO.EmployeeDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "Employee")
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer employeeId;
    @ManyToOne
    @JoinColumn(name = "adminId", foreignKey = @ForeignKey(name = "adminId"))
    private Admin admin;
    private String fullName;
    private String email;
    private String phone;

    public static Employee toEntity(EmployeeDto employeeDto) {
        Employee employee = Employee.builder().
                employeeId(employeeDto.getEmployeeId()).
                fullName(employeeDto.getFullName()).
                email(employeeDto.getEmail()).
                phone(employeeDto.getPhone())
                .build();
        if (employeeDto.getAdminId() != null) {
            Admin adminobj = new Admin();
            adminobj.setAdminId(employeeDto.getAdminId());
            employee.setAdmin(adminobj);
        }
        return employee;
    }



}
