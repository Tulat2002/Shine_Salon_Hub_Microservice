package com.devanktu.client;

import com.devanktu.dto.BookingDto;
import com.devanktu.dto.PaymentLinkResponse;
import com.devanktu.dto.PaymentMethod;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("SHINE-PAYMENT-SERVICE")
public interface PaymentFeignClient {

    @PostMapping("/api/payments/create")
    ResponseEntity<PaymentLinkResponse> createPaymentLink(@RequestBody BookingDto booking,
                                                          @RequestParam PaymentMethod paymentMethod,
                                                          @RequestHeader("Authorization") String jwt);

}
