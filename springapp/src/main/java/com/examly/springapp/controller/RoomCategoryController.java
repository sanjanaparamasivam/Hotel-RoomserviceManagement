package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    public RoomCategoryController() {
        System.out.println("RoomCategoryController loaded!");
    }

    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(@RequestBody RoomCategory category) {
        return new ResponseEntity<>(roomCategoryService.createCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllCategories();
        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        return roomCategoryService.getCategoryById(id)
                .map(category -> new ResponseEntity<Object>(category, HttpStatus.OK))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Room category not found")); // Required for Day 6
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateRoomCategory(@PathVariable Long id, @RequestBody RoomCategory category) {
        RoomCategory updated = roomCategoryService.updateCategory(id, category);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        roomCategoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<RoomCategory>> getPaginatedCategories(
            @PathVariable int pageNo, 
            @PathVariable int pageSize) {
        return ResponseEntity.ok(roomCategoryService.getPaginatedCategories(pageNo, pageSize));
    }
}