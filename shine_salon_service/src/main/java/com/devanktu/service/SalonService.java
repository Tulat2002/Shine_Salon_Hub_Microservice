package com.devanktu.service;

import com.devanktu.domain.Salon;
import com.devanktu.payload.request.SalonDto;
import com.devanktu.payload.request.UserDto;

import java.util.List;

public interface SalonService {

    Salon createSalon(SalonDto salonDto, UserDto userDto);

    Salon updateSalon(SalonDto salonDto, UserDto userDto, Long salonId) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity(String city);

    Salon deleteSalonById(Long salonId) throws Exception;

}
