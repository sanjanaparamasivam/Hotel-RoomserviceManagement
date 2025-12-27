package com.examly.springapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {
    @Autowired private GuestRepo repo;
    public Guest addGuest(Guest g) { return repo.save(g); }
    public List<Guest> getAllGuests() { return repo.findAll(); }
    public Guest getGuestById(Long id) { return repo.findById(id).orElse(null); }
    public Guest updateGuest(Long id, Guest g) {
        if (repo.existsById(id)) { g.setGuestId(id); return repo.save(g); }
        return null;
    }
    public List<Guest> getGuestsByPhone(String p) { return repo.findByPhone(p); }
    public List<Guest> getGuestsByEmail(String e) { return repo.findByEmail(e); }
}