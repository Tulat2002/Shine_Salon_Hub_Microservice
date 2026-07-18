package com.devanktu.controller;

import com.devanktu.client.PaymentFeignClient;
import com.devanktu.client.SalonFeignClient;
import com.devanktu.client.ServiceOfferingFeignClient;
import com.devanktu.client.UserFeignClient;
import com.devanktu.domain.Booking;
import com.devanktu.domain.BookingStatus;
import com.devanktu.domain.SalonReport;
import com.devanktu.dto.*;
import com.devanktu.mapper.BookingMapper;
import com.devanktu.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService bookingService;
    private final PaymentFeignClient paymentFeignClient;
    private final UserFeignClient userFeignClient;
    private final SalonFeignClient salonFeignClient;
    private final ServiceOfferingFeignClient serviceOfferingFeignClient;

    public BookingController(BookingService bookingService, PaymentFeignClient paymentFeignClient, UserFeignClient userFeignClient, SalonFeignClient salonFeignClient, ServiceOfferingFeignClient serviceOfferingFeignClient) {
        this.bookingService = bookingService;
        this.paymentFeignClient = paymentFeignClient;
        this.userFeignClient = userFeignClient;
        this.salonFeignClient = salonFeignClient;
        this.serviceOfferingFeignClient = serviceOfferingFeignClient;
    }

    @PostMapping("bookings")
    public ResponseEntity<PaymentLinkResponse> createBooking(@RequestParam Long salonId,
                                                 @RequestParam PaymentMethod paymentMethod,
                                                 @RequestBody BookingRequest bookingRequest,
                                                 @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto userDto = this.userFeignClient.getUserProfile(jwt).getBody();

        SalonDto salonDto = this.salonFeignClient.getSalonById(salonId).getBody();

        Set<ServiceDto> serviceDtoSet = this.serviceOfferingFeignClient
                .getServicesByIds(bookingRequest.getServiceIds()).getBody();

        if (serviceDtoSet.isEmpty()){
            throw new Exception("Service not found");
        }

        Booking booking = this.bookingService.createBooking(bookingRequest, userDto, salonDto, serviceDtoSet);

        Set<ServiceDto> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDto customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();

        BookingDto bookingDto = BookingMapper.toDto(booking, services, salonDto, customer);

        PaymentLinkResponse paymentLinkResponse = this.paymentFeignClient
                .createPaymentLink(bookingDto, paymentMethod, jwt).getBody();

//        PaymentLinkResponse fake = new PaymentLinkResponse();
//        fake.setPayment_link_url("http://localhost:3000/success");

        return ResponseEntity.ok(paymentLinkResponse);
    }

    @GetMapping("/bookings/customer")
    public ResponseEntity<Set<BookingDto>> getBookingsByCustomer(@RequestHeader("Authorization") String jwt) throws Exception {

        UserDto userDto = this.userFeignClient.getUserProfile(jwt).getBody();

        if (userDto == null || userDto.getId() == null) {
            throw new Exception("User is not found from jwt");
        }

        List<Booking> bookings = this.bookingService.getBookingsByCustomer(userDto.getId());

        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    @GetMapping("/bookings/salon")
    public ResponseEntity<Set<BookingDto>> getBookingsBySalon(@RequestHeader("Authorization") String jwt) throws Exception {

        SalonDto salonDto = this.salonFeignClient.getSalonByOwnerId(jwt).getBody();

        List<Booking> bookings = this.bookingService.getBookingsBySalon(salonDto.getId());
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    @GetMapping("/bookings/{bookingId}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId) throws Exception {
        Booking booking = this.bookingService.getBookingById(bookingId);
        Set<ServiceDto> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDto customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();
        SalonDto salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
        return ResponseEntity.ok(BookingMapper.toDto(booking, services, salon, customer));
    }

    @PutMapping("/bookings/{bookingId}/status")
    public ResponseEntity<BookingDto> updateBookingStatus(@PathVariable Long bookingId,
                                                          @RequestParam BookingStatus status) throws Exception {
        Booking booking = this.bookingService.updateBooking(bookingId, status);
        Set<ServiceDto> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDto customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();
        SalonDto salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
        return ResponseEntity.ok(BookingMapper.toDto(booking, services, salon, customer));
    }

    @GetMapping("/bookings/slots/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotDto>> getBookedSlot(@PathVariable Long salonId,
                                                              @RequestParam LocalDate date) throws Exception {
        List<Booking> bookings = this.bookingService.getBookingsByDate(date, salonId);

        List<BookingSlotDto> slotDtos = bookings.stream()
                .map(booking -> {
                    BookingSlotDto slotDto = new BookingSlotDto();
                    slotDto.setStartTime(booking.getStartTime());
                    slotDto.setEndTime(booking.getEndTime());
                    return slotDto;
                }).collect(Collectors.toList());
        return ResponseEntity.ok(slotDtos);
    }

    @GetMapping("/bookings/report")
    public ResponseEntity<SalonReport> getSalonReport(@RequestHeader("Authorization") String jwt) throws Exception {
        SalonDto salonDto = this.salonFeignClient.getSalonByOwnerId(jwt).getBody();
        SalonReport salonReport = this.bookingService.getSalonReport(salonDto.getId());
        return ResponseEntity.ok(salonReport);
    }

    private Set<BookingDto> getBookingDtos(List<Booking> bookings) {
        return bookings.stream()
                .map(booking -> {
                    Set<ServiceDto> services = serviceOfferingFeignClient
                            .getServicesByIds(booking.getServiceIds()).getBody();

                    SalonDto salon;
                    UserDto user;

                    try {
                        salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
                        user = userFeignClient.getUserById(booking.getCustomerId()).getBody();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    return BookingMapper.toDto(booking, services, salon, user);
                }).collect(Collectors.toSet());
    }

}
