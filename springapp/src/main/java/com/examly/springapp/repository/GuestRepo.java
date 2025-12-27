package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Guest;

@Repository
public interface GuestRepo extends JpaRepository<Guest, Long> {
    // Day 11 & 12: These method names must match exactly for the search tests
    List<Guest> findByPhone(String phone);
    List<Guest> findByEmail(String email);
}