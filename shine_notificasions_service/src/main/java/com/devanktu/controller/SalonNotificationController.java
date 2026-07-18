package com.devanktu.controller;

import com.devanktu.client.BookingFeignClient;
import com.devanktu.domain.Notification;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.NotificationDto;
import com.devanktu.mapper.NotificationMapper;
import com.devanktu.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications/salon-owner")
public class SalonNotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    public SalonNotificationController(NotificationService notificationService, BookingFeignClient bookingFeignClient) {
        this.notificationService = notificationService;
        this.bookingFeignClient = bookingFeignClient;
    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<NotificationDto>> getNotificationsBySalonId(@PathVariable Long salonId) {
        List<Notification> notifications = this.notificationService.getAllNotificationBySalonId(salonId);

        List<NotificationDto> notificationDtos = notifications.stream().map(
                (notification -> {
                    BookingDto bookingDto = null;
                    try{
                        bookingDto = this.bookingFeignClient.getBookingById(notification.getBookingId()).getBody();
                    }catch (Exception e){
                        throw new RuntimeException(e);
                    }
                    return NotificationMapper.toDto(notification, bookingDto);
                })
        ).collect(Collectors.toList());
        return ResponseEntity.ok(notificationDtos);
    }

}
