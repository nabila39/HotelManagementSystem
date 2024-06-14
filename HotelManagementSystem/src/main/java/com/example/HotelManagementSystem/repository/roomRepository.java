package com.example.HotelManagementSystem.repository;

import com.example.HotelManagementSystem.entity.Rooms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface roomRepository  extends JpaRepository<Rooms, Integer> {
}
