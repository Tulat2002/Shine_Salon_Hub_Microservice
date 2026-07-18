package com.devanktu.service;

import com.devanktu.domain.Notification;
import com.devanktu.dto.NotificationDto;

import java.util.List;

public interface NotificationService {

    NotificationDto createNotification(Notification notification) throws Exception;

    List<Notification> getAllNotificationByUserId(Long userId);

    List<Notification> getAllNotificationBySalonId(Long salonId);

    Notification markNotificationAsRead(Long notificationId) throws Exception;

}
