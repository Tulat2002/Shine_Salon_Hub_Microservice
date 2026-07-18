package com.devanktu.messaging;

import com.devanktu.dto.NotificationDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public NotificationEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    
    public void sendNotification(Long bookingId, Long userId, Long salonId) {

        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setBookingId(bookingId);
        notificationDto.setUserId(userId);
        notificationDto.setSalonId(salonId);
        notificationDto.setDescription("new booking got confirmed");
        notificationDto.setType("BOOKING");

        this.rabbitTemplate.convertAndSend("notification-queue", notificationDto);
        
    }
    
}
