package com.example.HotelManagementSystem.entity;

import com.example.HotelManagementSystem.DTO.customerDto;
import com.example.HotelManagementSystem.DTO.roomsDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "Customer")
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private int role =0;

    public static Customer toEntity(customerDto dto){
        return Customer.builder().
                customerId(dto.getCustomerId()).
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
