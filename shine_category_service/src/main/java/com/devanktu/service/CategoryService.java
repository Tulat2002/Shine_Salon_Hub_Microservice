package com.devanktu.service;

import com.devanktu.domain.Category;
import com.devanktu.payload.SalonDto;

import java.util.Set;

public interface CategoryService {

    Category saveCategory(Category category, SalonDto salonDto);

    Set<Category> getAllCategoriesBySalon(Long id);

    Category getCategoryById(Long id) throws Exception;

    void deleteCategoryById(Long id, Long salonId) throws Exception;

    Category findByIdAndSalonId(Long id, Long salonId) throws Exception;

}
