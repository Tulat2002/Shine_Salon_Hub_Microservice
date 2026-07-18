package com.devanktu.controller;

import com.devanktu.client.SalonFeignClient;
import com.devanktu.domain.Booking;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.UserDto;
import com.devanktu.service.BookingService;
import com.devanktu.service.impl.BookingChartServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings/chart")
public class ChartController {

    private final BookingChartServiceImpl bookingChartService;
    private final BookingService bookingService;
    private final SalonFeignClient salonFeignClient;

    public ChartController(BookingChartServiceImpl bookingChartService, BookingService bookingService, SalonFeignClient salonFeignClient) {
        this.bookingChartService = bookingChartService;
        this.bookingService = bookingService;
        this.salonFeignClient = salonFeignClient;
    }

    @GetMapping("/earnings")
    public ResponseEntity<List<Map<String, Object>>> getEarningsChartData(
            @RequestHeader("Authorization") String jwt) throws Exception {

        //UserDto user = userService.getUserFromJwtToken(jwt).getBody();

        SalonDto salon = salonFeignClient.getSalonByOwnerId(jwt).getBody();

        List<Booking> bookings = bookingService.getBookingsBySalon(salon.getId());

        // Generate chart data
        List<Map<String, Object>> chartData = bookingChartService
                .generateEarningsChartData(bookings);

        return ResponseEntity.ok(chartData);
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<Map<String, Object>>> getBookingsChartData(
            @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDto salon = salonFeignClient.getSalonByOwnerId(jwt).getBody();
        List<Booking> bookings = bookingService.getBookingsBySalon(salon.getId());

        // Generate chart data
        List<Map<String, Object>> chartData = bookingChartService
                .generateBookingCountChartData(bookings);

        return ResponseEntity.ok(chartData);
    }

}
