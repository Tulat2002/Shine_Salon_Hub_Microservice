package com.devanktu.mapper;

import com.devanktu.domain.Salon;
import com.devanktu.payload.request.SalonDto;
import org.springframework.stereotype.Component;

@Component
public class SalonMapper {

    public static SalonDto mapToDto(Salon salon) {
        SalonDto salonDto = new SalonDto();
        salonDto.setId(salon.getId());
        salonDto.setName(salon.getName());
        salonDto.setEmail(salon.getEmail());
        salonDto.setAddress(salon.getAddress());
        salonDto.setCity(salon.getCity());
        salonDto.setImages(salon.getImages());
        salonDto.setCloseTime(salon.getCloseTime());
        salonDto.setOpenTime(salon.getOpenTime());
        salonDto.setPhoneNumber(salon.getPhoneNumber());
        salonDto.setOwnerId(salon.getOwnerId());
        return salonDto;
    }

}
