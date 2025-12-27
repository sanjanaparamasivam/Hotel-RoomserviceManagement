package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    public RoomController() {
        System.out.println("RoomController loaded!");
    }

    @Autowired
    private RoomService service;

    // Add a new room
    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room r) {
        return new ResponseEntity<>(service.addRoom(r), HttpStatus.CREATED);
    }

    // Get all rooms
    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(service.getAllRooms());
    }

    // Get room by ID
    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable Long id) {
        Room room = service.getRoomById(id);
        if (room == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(room);
    }

    // Update room
    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room r) {
        Room updated = service.updateRoom(id, r);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // ✅ Get rooms by category (Day12_testGetRoomsByCategoryName)
    @GetMapping("/category/{name}")
    public ResponseEntity<List<Room>> getRoomsByCategory(@PathVariable String name) {
        List<Room> rooms = service.getRoomsByCategory(name);
        return ResponseEntity.ok(rooms);
    }

    // ✅ Get room by number (Day12_testGetRoomByNumber and NotFound)
    @GetMapping("/number/{num}")
    public ResponseEntity<?> getRoomByNumber(@PathVariable String num) {
        List<Room> rooms = service.getRoomByNumber(num);
        if (rooms.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No room found with number: " + num);
        }
        return ResponseEntity.ok(rooms);
    }
}
