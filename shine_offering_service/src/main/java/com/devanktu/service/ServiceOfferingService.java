package com.devanktu.service;

import com.devanktu.domain.ServiceOffering;
import com.devanktu.dto.CategoryDto;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.ServiceDto;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDto salonDto, ServiceDto serviceDto, CategoryDto categoryDto);

    ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId);

    Set<ServiceOffering> getServicesByIds(Set<Long> serviceIds);

    ServiceOffering getServiceById(Long serviceId) throws Exception;

}
