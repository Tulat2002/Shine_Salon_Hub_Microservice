package com.devanktu.service;

import com.devanktu.domain.Booking;
import com.devanktu.domain.BookingStatus;
import com.devanktu.domain.PaymentOrder;
import com.devanktu.domain.SalonReport;
import com.devanktu.dto.BookingRequest;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.ServiceDto;
import com.devanktu.dto.UserDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking, UserDto userDto, SalonDto salonDto, Set<ServiceDto> serviceDtoSet) throws Exception;

    List<Booking> getBookingsByCustomer(Long customerId);

    List<Booking> getBookingsBySalon(Long salonId);

    Booking getBookingById(Long id) throws Exception;

    Booking updateBooking(Long bookingId, BookingStatus bookingStatus) throws Exception;

    List<Booking> getBookingsByDate(LocalDate date, Long salonId);

    SalonReport getSalonReport(Long salonId);

    Booking bookingSuccess(PaymentOrder paymentOrder) throws Exception;

}
