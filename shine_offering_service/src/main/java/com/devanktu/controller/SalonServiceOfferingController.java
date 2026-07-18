package com.devanktu.controller;

import com.devanktu.client.CategoryFeignClient;
import com.devanktu.client.SalonFeignClient;
import com.devanktu.domain.ServiceOffering;
import com.devanktu.dto.CategoryDto;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.ServiceDto;
import com.devanktu.service.ServiceOfferingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;
    private final SalonFeignClient salonFeignClient;
    private final CategoryFeignClient categoryFeignClient;

    public SalonServiceOfferingController(ServiceOfferingService serviceOfferingService, SalonFeignClient salonFeignClient, CategoryFeignClient categoryFeignClient) {
        this.serviceOfferingService = serviceOfferingService;
        this.salonFeignClient = salonFeignClient;
        this.categoryFeignClient = categoryFeignClient;
    }

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(@RequestBody ServiceDto serviceDto,
                                                         @RequestHeader("Authorization") String jwt) throws Exception {
        SalonDto salonDto = this.salonFeignClient.getSalonByOwnerId(jwt).getBody();

        CategoryDto categoryDto = this.categoryFeignClient
                .getCategoriesByIdAndSalon(serviceDto.getCategory(), salonDto.getId()).getBody();

        ServiceOffering serviceOfferings = this.serviceOfferingService
                .createService(salonDto, serviceDto, categoryDto);

        return ResponseEntity.ok(serviceOfferings);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceOffering> updateService(@PathVariable("id") Long id,
                                                         @RequestBody ServiceOffering serviceOffering) throws Exception {

        ServiceOffering serviceOfferings = this.serviceOfferingService
                .updateService(id, serviceOffering);

        return ResponseEntity.ok(serviceOfferings);
    }

}
