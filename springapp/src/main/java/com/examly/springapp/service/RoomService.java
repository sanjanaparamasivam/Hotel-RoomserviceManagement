package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Room;

public interface RoomService {

    Room addRoom(Room room);

    List<Room> getAllRooms();

    Room getRoomById(Long id);

    Room updateRoom(Long id, Room room);

    // ✅ REQUIRED FOR DAY 12 TEST CASES
    List<Room> getRoomsByCategory(String categoryName);

    List<Room> getRoomByNumber(String roomNumber);
}
