package com.devanktu.service.impl;

import com.devanktu.domain.Booking;
import com.devanktu.domain.BookingStatus;
import com.devanktu.domain.PaymentOrder;
import com.devanktu.domain.SalonReport;
import com.devanktu.dto.BookingRequest;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.ServiceDto;
import com.devanktu.dto.UserDto;
import com.devanktu.repository.BookingRepository;
import com.devanktu.service.BookingService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;


    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking createBooking(BookingRequest booking, UserDto userDto, SalonDto salonDto,
                                 Set<ServiceDto> serviceDtoSet) throws Exception {

        int totalDuration = serviceDtoSet.stream().mapToInt(ServiceDto::getDuration).sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isSlotAvailable = isTimeSlotAvailable(salonDto, bookingStartTime, bookingEndTime);

        int totalPrice = serviceDtoSet.stream().mapToInt(ServiceDto::getPrice).sum();

        Set<Long> idList = serviceDtoSet.stream().map(ServiceDto::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(userDto.getId());
        newBooking.setSalonId(salonDto.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return this.bookingRepository.save(newBooking);
    }

    @Override
    public List<Booking> getBookingsByCustomer(Long customerId) {
        return this.bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsBySalon(Long salonId) {
        return this.bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {
        Booking booking = this.bookingRepository.findById(id).orElse(null);
        if (booking == null) {
            throw new Exception("Booking not found.");
        }
        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus bookingStatus) throws Exception {
        Booking booking = this.getBookingById(bookingId);
        booking.setStatus(bookingStatus);
        return this.bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {
        List<Booking> allBookings = this.getBookingsBySalon(salonId);

        if (date == null) {
            return allBookings;
        }
        return allBookings.stream()
                .filter(booking -> isSameDate(booking.getStartTime(), date)
                        || isSameDate(booking.getEndTime(), date))
                .collect(Collectors.toList());
    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
        List<Booking> bookings = this.getBookingsBySalon(salonId);

        int totalEarnings = bookings.stream().mapToInt(Booking::getTotalPrice).sum();

        Integer totalBooking = bookings.size();

        List<Booking> cancelledBooking = bookings.stream()
                .filter(booking -> booking.getStatus().equals(BookingStatus.CANCELLED))
                .collect(Collectors.toList());

        Double totalRefund = cancelledBooking.stream().mapToDouble(Booking::getTotalPrice).sum();

        SalonReport salonReport = new SalonReport();
        salonReport.setSalonId(salonId);
        salonReport.setCancelledBookings(cancelledBooking.size());
        salonReport.setTotalBookings(totalBooking);
        salonReport.setTotalEarnings(totalEarnings);
        salonReport.setTotalRefund(totalRefund);
        //salonReport.setTotalBookings(totalBooking);
        return salonReport;
    }

    @Override
    public Booking bookingSuccess(PaymentOrder paymentOrder) throws Exception {
        Booking existingBooking = this.getBookingById(paymentOrder.getBookingId());
        existingBooking.setStatus(BookingStatus.CONFIRMED);
        return this.bookingRepository.save(existingBooking);
    }

    private Boolean isTimeSlotAvailable(SalonDto salonDto, LocalDateTime bookingStartTime, LocalDateTime bookingEndTime) throws Exception {
        List<Booking> existingBookings = this.getBookingsBySalon(salonDto.getId());
        LocalDateTime salonOpenTime = salonDto.getOpenTime().atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = salonDto.getCloseTime().atDate(bookingEndTime.toLocalDate());

//        LocalDate date = bookingStartTime.toLocalDate();
//
//        LocalDateTime salonOpenTime = salonDto.getOpenTime().atDate(date);
//        LocalDateTime salonCloseTime = salonDto.getCloseTime().atDate(date);

        if (bookingStartTime.isBefore(salonOpenTime) || bookingEndTime.isAfter(salonCloseTime)) {
            throw new Exception("Booking time must be within salon's working hours");
        }

        for (Booking existingBooking : existingBookings) {
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            if (bookingStartTime.isBefore(existingBookingEndTime) && bookingEndTime.isAfter(existingBookingStartTime)) {
                throw new Exception("Slot not available, choose different time.");
            }
            if (bookingStartTime.isEqual(existingBookingEndTime) || bookingEndTime.isEqual(existingBookingEndTime)) {
                throw new Exception("Slot not available, choose different time.");
            }
        }
        return true;
    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date){
        return dateTime.toLocalDate().isEqual(date);
    }

}
