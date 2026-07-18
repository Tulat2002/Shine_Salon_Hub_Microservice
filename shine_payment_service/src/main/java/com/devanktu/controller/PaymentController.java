package com.devanktu.controller;

import com.devanktu.client.UserFeignClient;
import com.devanktu.domain.PaymentOrder;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.PaymentLinkResponse;
import com.devanktu.dto.PaymentMethod;
import com.devanktu.dto.UserDto;
import com.devanktu.service.PaymentService;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserFeignClient userFeignClient;

    public PaymentController(PaymentService paymentService, UserFeignClient userFeignClient) {
        this.paymentService = paymentService;
        this.userFeignClient = userFeignClient;
    }

    @PostMapping("/payments/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(@RequestBody BookingDto booking,
                                                                 @RequestParam PaymentMethod paymentMethod,
                                                                 @RequestHeader("Authorization") String jwt) throws Exception {

        UserDto user = this.userFeignClient.getUserProfile(jwt).getBody();

        PaymentLinkResponse response = this.paymentService.createOrder(user, booking, paymentMethod);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/payments/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderById(@PathVariable("paymentOrderId") Long paymentOrderId) throws Exception {
        PaymentOrder res = this.paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/payments/procees")
    public ResponseEntity<Boolean> proceedPayment(@RequestParam String paymentId, @RequestParam String paymentLinkId) throws RazorpayException {
        PaymentOrder paymentOrder = this.paymentService.getPaymentOrderByPaymentId(paymentLinkId);
        Boolean res = this.paymentService.processPayment(paymentOrder, paymentId, paymentLinkId);
        return ResponseEntity.ok(res);
    }

}
