package com.devanktu.service.impl;

import com.devanktu.domain.Category;
import com.devanktu.payload.SalonDto;
import com.devanktu.repository.CategoryRepository;
import com.devanktu.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @Override
    public Category saveCategory(Category category, SalonDto salonDto) {
        Category newCategory = new Category();
        newCategory.setName(category.getName());
        newCategory.setSalonId(salonDto.getId());
        newCategory.setImage(category.getImage());
        return this.categoryRepository.save(newCategory);
    }

    @Override
    public Set<Category> getAllCategoriesBySalon(Long id) {
        return this.categoryRepository.findBySalonId(id);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        Category category = this.categoryRepository.findById(id).orElse(null);
        if (category == null) {
            throw new Exception("Category not exist with id " + id);
        }
        return category;
    }

    @Override
    public void deleteCategoryById(Long id, Long salonId) throws Exception {
        Category category = this.getCategoryById(id);
        if (!category.getSalonId().equals(salonId)) {
            throw new Exception("You dont have permission to delete this category");
        }
        this.categoryRepository.deleteById(id);
    }

    @Override
    public Category findByIdAndSalonId(Long id, Long salonId) throws Exception {
        Category category = this.categoryRepository.findByIdAndSalonId(id, salonId);
        if (category == null) {
            throw new Exception("Category not found...");
        }
        return category;
    }
}
