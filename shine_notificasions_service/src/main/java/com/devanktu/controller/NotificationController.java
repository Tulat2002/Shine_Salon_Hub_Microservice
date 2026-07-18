package com.devanktu.controller;

import com.devanktu.client.BookingFeignClient;
import com.devanktu.domain.Notification;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.NotificationDto;
import com.devanktu.mapper.NotificationMapper;
import com.devanktu.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    public NotificationController(NotificationService notificationService, BookingFeignClient bookingFeignClient) {
        this.notificationService = notificationService;
        this.bookingFeignClient = bookingFeignClient;
    }

    @PostMapping
    public ResponseEntity<NotificationDto> createNotification(@RequestBody Notification notification) throws Exception {
        return ResponseEntity.ok(this.notificationService.createNotification(notification));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationDto>> getNotificationsByUserId(@PathVariable Long userId) {
        List<Notification> notifications = this.notificationService.getAllNotificationByUserId(userId);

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

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDto> markNotificationAsRead(@PathVariable Long notificationId) throws Exception {
        Notification notification = this.notificationService.markNotificationAsRead(notificationId);
        BookingDto bookingDto = this.bookingFeignClient.getBookingById(notification.getBookingId()).getBody();
        return ResponseEntity.ok(NotificationMapper.toDto(notification, bookingDto));
    }

    @PostMapping("dummy")
    public ResponseEntity<?> dummyController(@RequestBody Notification notification) throws Exception {
        return ResponseEntity.ok(notificationService.createNotification(notification));
    }

}
