package com.devanktu.service.impl;

import com.devanktu.domain.Salon;
import com.devanktu.payload.request.SalonDto;
import com.devanktu.payload.request.UserDto;
import com.devanktu.repository.SalonRepository;
import com.devanktu.service.SalonService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    public SalonServiceImpl(SalonRepository salonRepository) {
        this.salonRepository = salonRepository;
    }

    @Override
    public Salon createSalon(SalonDto salonDto, UserDto userDto) {
        Salon newSalon = new Salon();
        newSalon.setName(salonDto.getName());
        newSalon.setAddress(salonDto.getAddress());
        newSalon.setEmail(salonDto.getEmail());
        newSalon.setCity(salonDto.getCity());
        newSalon.setImages(salonDto.getImages());
        newSalon.setOwnerId(userDto.getId());
        newSalon.setOpenTime(salonDto.getOpenTime());
        newSalon.setCloseTime(salonDto.getCloseTime());
        newSalon.setPhoneNumber(salonDto.getPhoneNumber());
        return this.salonRepository.save(newSalon);
    }

    @Override
    public Salon updateSalon(SalonDto salonDto, UserDto userDto, Long salonId) throws Exception {
        Salon existingSalon = this.salonRepository.findById(salonId).orElse(null);
        if (!salonDto.getOwnerId().equals(userDto.getId())) {
            throw new Exception("You dont have permission to update this salon");
        }
        if (existingSalon != null) {
            existingSalon.setCity(salonDto.getCity());
            existingSalon.setName(salonDto.getName());
            existingSalon.setAddress(salonDto.getAddress());
            existingSalon.setEmail(salonDto.getEmail());
            existingSalon.setImages(salonDto.getImages());
            existingSalon.setOpenTime(salonDto.getOpenTime());
            existingSalon.setCloseTime(salonDto.getCloseTime());
            existingSalon.setOwnerId(userDto.getId());
            existingSalon.setPhoneNumber(salonDto.getPhoneNumber());

            return this.salonRepository.save(existingSalon);
        }
        throw new Exception("Salon not found");
    }

    @Override
    public List<Salon> getAllSalons() {
        return this.salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Salon salon = this.salonRepository.findById(salonId).orElse(null);
        if (salon == null) {
            throw new Exception("Salon not found.");
        }
        return salon;
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return this.salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return this.salonRepository.searchSalons(city);
    }

    @Override
    public Salon deleteSalonById(Long salonId) throws Exception {
        Optional<Salon> optionalSalon = this.salonRepository.findById(salonId);
        if (optionalSalon.isPresent()) {
            this.salonRepository.delete(optionalSalon.get());
        }
        throw new Exception("Not found");
    }
}
