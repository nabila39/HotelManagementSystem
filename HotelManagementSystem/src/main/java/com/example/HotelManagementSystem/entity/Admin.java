package com.example.HotelManagementSystem.entity;

import com.example.HotelManagementSystem.DTO.AdminDto;
import com.example.HotelManagementSystem.DTO.customerDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "Admin")
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Admin {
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
    public static Admin toEntity(AdminDto dto){
        return Admin.builder().
                adminId(dto.getAdminId()).
                username(dto.getUsername()).
                password(dto.getPassword()).
                fullName(dto.getFullName()).
                email(dto.getEmail()).
                phone(dto.getPhone()).
                address(dto.getAddress()).
                role(dto.getRole()).
                build();
    }
}
