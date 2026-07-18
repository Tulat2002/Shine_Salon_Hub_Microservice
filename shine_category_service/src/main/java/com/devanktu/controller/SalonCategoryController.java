package com.devanktu.controller;

import com.devanktu.client.SalonFeignClient;
import com.devanktu.domain.Category;
import com.devanktu.payload.SalonDto;
import com.devanktu.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/categories/salon-owner")
public class SalonCategoryController {

    private final CategoryService categoryService;
    private final SalonFeignClient salonFeignClient;

    public SalonCategoryController(CategoryService categoryService, SalonFeignClient salonFeignClient) {
        this.categoryService = categoryService;
        this.salonFeignClient = salonFeignClient;
    }

    @PostMapping()
    public ResponseEntity<Category> createCategory(@RequestBody Category category,
                                                   @RequestHeader("Authorization") String jwt) throws Exception {
        SalonDto salonDto = this.salonFeignClient.getSalonByOwnerId(jwt).getBody();

        Category categories = this.categoryService.saveCategory(category, salonDto);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/salon/{salonId}/category/{id}")
    public ResponseEntity<Category> getCategoriesByIdAndSalonId(@PathVariable Long id, @PathVariable Long salonId) throws Exception {
        Category category = this.categoryService.findByIdAndSalonId(id, salonId);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategoryById(@PathVariable Long id,
                                                     @RequestHeader("Authorization") String jwt) throws Exception {
        SalonDto salonDto = this.salonFeignClient.getSalonByOwnerId(jwt).getBody();

        this.categoryService.deleteCategoryById(id, salonDto.getId());

        return ResponseEntity.ok("Category deleted successfully");
    }

}
