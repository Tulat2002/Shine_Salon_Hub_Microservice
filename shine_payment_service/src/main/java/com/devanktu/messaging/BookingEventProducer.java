package com.devanktu.messaging;

import com.devanktu.domain.PaymentOrder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookingEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public BookingEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendBookingUpdateEvent(PaymentOrder paymentOrder) {
        this.rabbitTemplate.convertAndSend("booking-queue", paymentOrder);
    }

}
