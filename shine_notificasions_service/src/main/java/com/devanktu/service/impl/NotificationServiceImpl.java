package com.devanktu.service.impl;

import com.devanktu.client.BookingFeignClient;
import com.devanktu.domain.Notification;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.NotificationDto;
import com.devanktu.mapper.NotificationMapper;
import com.devanktu.repository.NotificationRepository;
import com.devanktu.service.NotificationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final BookingFeignClient bookingFeignClient;
    private final RealTimeCommunicationService realTimeCommunicationService;

    public NotificationServiceImpl(NotificationRepository notificationRepository, BookingFeignClient bookingFeignClient, RealTimeCommunicationService realTimeCommunicationService) {
        this.notificationRepository = notificationRepository;
        this.bookingFeignClient = bookingFeignClient;
        this.realTimeCommunicationService = realTimeCommunicationService;
    }

    @Override
    public NotificationDto createNotification(Notification notification) throws Exception {

        Notification savedNotification = this.notificationRepository.save(notification);

        BookingDto bookingDto = this.bookingFeignClient.getBookingById(savedNotification.getBookingId()).getBody();

        NotificationDto notificationDto = NotificationMapper.toDto(savedNotification, bookingDto);

        realTimeCommunicationService.sendNotification(notificationDto);

        return notificationDto;
    }

    @Override
    public List<Notification> getAllNotificationByUserId(Long userId) {
        return this.notificationRepository.findByUserId(userId);
    }

    @Override
    public List<Notification> getAllNotificationBySalonId(Long salonId) {
        return this.notificationRepository.findBySalonId(salonId);
    }

    @Override
    public Notification markNotificationAsRead(Long notificationId) throws Exception {
        return this.notificationRepository.findById(notificationId)
                .map(notification -> {
                    notification.setIsRead(true);
                    return this.notificationRepository.save(notification);
                }).orElseThrow(() -> new Exception("Notification not found."));
    }
}
