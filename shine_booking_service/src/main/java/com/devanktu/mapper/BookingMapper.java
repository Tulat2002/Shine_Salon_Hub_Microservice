package com.devanktu.mapper;

import com.devanktu.domain.Booking;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.ServiceDto;
import com.devanktu.dto.UserDto;

import java.util.List;
import java.util.Set;

public class BookingMapper {

    public static BookingDto toDto(Booking booking, Set<ServiceDto> services, SalonDto salon, UserDto user) {

        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCustomerId(booking.getCustomerId());
        bookingDto.setServiceIds(booking.getServiceIds());
        bookingDto.setSalonId(booking.getSalonId());
        bookingDto.setStatus(booking.getStatus());
        bookingDto.setStartTime(booking.getStartTime());
        bookingDto.setEndTime(booking.getEndTime());
        bookingDto.setTotalPrice(booking.getTotalPrice());

        bookingDto.setSalon(salon);
        bookingDto.setServices(services);
        bookingDto.setUser(user);
        return bookingDto;

    }

}
