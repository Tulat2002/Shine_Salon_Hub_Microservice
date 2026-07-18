package com.devanktu.client;

import com.devanktu.dto.CategoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient("SHINE-CATEGORY-SERVICE")
public interface CategoryFeignClient {

//    @GetMapping("/api/categories/{id}")
//    ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long id) throws Exception;

    @GetMapping("/api/categories/salon-owner/salon/{salonId}/category/{id}")
    ResponseEntity<CategoryDto> getCategoriesByIdAndSalon(@PathVariable Long id,
                                                          @PathVariable Long salonId) throws Exception;

}
