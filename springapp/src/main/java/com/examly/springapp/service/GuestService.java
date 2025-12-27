package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Guest;

public interface GuestService {

    Guest addGuest(Guest guest);

    List<Guest> getAllGuests();

    Guest getGuestById(Long id);

    Guest updateGuest(Long id, Guest guest);

    List<Guest> getGuestsByPhone(String phone);

    // ✅ MUST BE PLURAL — REQUIRED FOR DAY 12
    List<Guest> getGuestsByEmail(String email);
}
