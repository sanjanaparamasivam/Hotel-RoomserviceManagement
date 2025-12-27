package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {
    RoomCategory createCategory(RoomCategory roomCategory);
    List<RoomCategory> getAllCategories();
    Optional<RoomCategory> getCategoryById(Long id);
    RoomCategory updateCategory(Long id, RoomCategory roomCategory);
    void deleteCategory(Long id);
    Page<RoomCategory> getPaginatedCategories(int pageNo, int pageSize);
}