package com.examly.springapp.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    @Autowired private RoomCategoryRepo repo;
    public RoomCategory createCategory(RoomCategory c) { return repo.save(c); }
    public List<RoomCategory> getAllCategories() { return repo.findAll(); }
    public Optional<RoomCategory> getCategoryById(Long id) { return repo.findById(id); }
    public RoomCategory updateCategory(Long id, RoomCategory c) {
        if (repo.existsById(id)) { c.setCategoryId(id); return repo.save(c); }
        return null;
    }
    public void deleteCategory(Long id) { repo.deleteById(id); }
    public Page<RoomCategory> getPaginatedCategories(int p, int s) {
        return repo.findAll(PageRequest.of(p, s, Sort.by("categoryName")));
    }
}