package com.example.HotelManagementSystem.DTO;

import com.example.HotelManagementSystem.entity.Rooms;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class roomsDto {
    private Integer roomId;
    private String floor;
    private String type;
    private Integer capacity;
    private String features;
    private double price;
    public static roomsDto ToDto(Rooms room){
        return roomsDto.builder().
                roomId(room.getRoomId()).
                floor(room.getFloor()).
                type(room.getType()).
                capacity(room.getCapacity()).
                features(room.getFeatures()).
                price(room.getPrice()).
                build();

    }

}
