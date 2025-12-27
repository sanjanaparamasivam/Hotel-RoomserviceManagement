package com.examly.springapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {
    @Autowired private RoomRepo repo;
    public Room addRoom(Room r) { return repo.save(r); }
    public List<Room> getAllRooms() { return repo.findAll(); }
    public Room getRoomById(Long id) { return repo.findById(id).orElse(null); }
    public Room updateRoom(Long id, Room r) {
        if (repo.existsById(id)) { r.setRoomId(id); return repo.save(r); }
        return null;
    }
    public List<Room> getRoomsByCategory(String n) { return repo.findByRoomCategoryCategoryName(n); }
    public List<Room> getRoomByNumber(String n) { return repo.findByRoomNumber(n); }
}