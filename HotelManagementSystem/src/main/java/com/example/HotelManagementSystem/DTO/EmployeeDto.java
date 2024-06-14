package com.example.HotelManagementSystem.DTO;

import com.example.HotelManagementSystem.entity.Customer;
import com.example.HotelManagementSystem.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private Integer employeeId;
    private Integer adminId;
    private String fullName;
    private String email;
    private String phone;
    public static EmployeeDto ToDto(Employee employee){
        return EmployeeDto.builder().
                employeeId(employee.getEmployeeId()).
                adminId(employee.getAdmin().getAdminId()).
                fullName(employee.getFullName()).
                email(employee.getEmail()).
                phone(employee.getPhone()).
                build();

    }


}
