package com.examly.springapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Booking;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    public BookingController() {
        System.out.println("BookingController loaded!");
    }

    // GET all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return List.of(
                new Booking(1L, "Alice", 101),
                new Booking(2L, "Bob", 102),
                new Booking(3L, "Charlie", 103)
        );
    }

    // GET booking by ID
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) {
        // For demo, return a dummy booking with the given ID
        return new Booking(id, "Test Guest", 101);
    }
}
