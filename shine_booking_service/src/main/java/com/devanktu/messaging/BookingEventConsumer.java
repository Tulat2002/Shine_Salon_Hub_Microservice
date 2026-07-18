package com.devanktu.messaging;

import com.devanktu.domain.PaymentOrder;
import com.devanktu.service.BookingService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BookingEventConsumer {

    private final BookingService bookingService;

    public BookingEventConsumer(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @RabbitListener(queues = "booking-queue")
    public void bookingUpdateListener(PaymentOrder paymentOrder) throws Exception {
        this.bookingService.bookingSuccess(paymentOrder);
    }

}
