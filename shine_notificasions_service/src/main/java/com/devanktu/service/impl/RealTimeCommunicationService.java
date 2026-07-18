package com.devanktu.service.impl;

import com.devanktu.dto.NotificationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RealTimeCommunicationService {

    private final SimpMessagingTemplate template;

    public void sendNotification(NotificationDto notificationDTO) {
        // Gửi thông báo đến người dùng cụ thể
        template.convertAndSend(
                "/notification/user/" + notificationDTO.getUserId(),
                notificationDTO
        );

        // Gửi thông báo đến salon cụ thể
        template.convertAndSend(
                "/notification/salon/" + notificationDTO.getSalonId(),
                notificationDTO
        );
    }
}