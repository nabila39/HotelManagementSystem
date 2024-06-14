package com.example.HotelManagementSystem.entity;

import com.example.HotelManagementSystem.DTO.roomsDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "Rooms")
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Rooms {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roomId;
    private String floor;
    private String type;
    private Integer capacity;
    private String features;
    private double price;
    public static Rooms toEntity(roomsDto dto){
        return Rooms.builder().
                roomId(dto.getRoomId()).
                floor(dto.getFloor()).
                type(dto.getType()).
                capacity(dto.getCapacity()).
                features(dto.getFeatures()).
                price(dto.getPrice()).
                build();
    }




}
