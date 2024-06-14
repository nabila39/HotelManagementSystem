package com.example.HotelManagementSystem.DTO;

import com.example.HotelManagementSystem.entity.Admin;
import com.example.HotelManagementSystem.entity.Customer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdminDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer adminId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private int role =1;
    public static AdminDto ToDto(Admin admin){
        return AdminDto.builder().
                adminId(admin.getAdminId()).
                username(admin.getUsername()).
                password(admin.getPassword()).
                fullName(admin.getFullName()).
                email(admin.getEmail()).
                phone(admin.getPhone()).
                address(admin.getAddress()).
                build();

    }
}
