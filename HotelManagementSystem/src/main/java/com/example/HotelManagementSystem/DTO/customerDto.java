package com.example.HotelManagementSystem.DTO;

import com.example.HotelManagementSystem.entity.Customer;
import com.example.HotelManagementSystem.entity.Rooms;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class customerDto {
    private Integer customerId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private int role =0;
    public static customerDto ToDto(Customer customer){
        return customerDto.builder().
                customerId(customer.getCustomerId()).
                username(customer.getUsername()).
                password(customer.getPassword()).
                fullName(customer.getFullName()).
                email(customer.getEmail()).
                phone(customer.getPhone()).
                address(customer.getAddress()).
                build();

    }
}
