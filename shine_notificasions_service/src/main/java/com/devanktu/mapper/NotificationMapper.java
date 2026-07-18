package com.devanktu.mapper;

import com.devanktu.domain.Notification;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.NotificationDto;

public class NotificationMapper {

    public static NotificationDto toDto(Notification notification, BookingDto bookingDto) {
        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setId(notification.getId());
        notificationDto.setType(notification.getType());
        notificationDto.setDescription(notification.getDescription());
        notificationDto.setIsRead(notification.getIsRead());
        notificationDto.setBookingId(bookingDto.getId());
        notificationDto.setUserId(notification.getUserId());
        notificationDto.setSalonId(notification.getSalonId());
        notificationDto.setCreatedAt(notification.getCreatedAt());
        return notificationDto;
    }

}
