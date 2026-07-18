package com.devanktu.service;

import com.devanktu.domain.PaymentOrder;
import com.devanktu.dto.BookingDto;
import com.devanktu.dto.PaymentLinkResponse;
import com.devanktu.dto.PaymentMethod;
import com.devanktu.dto.UserDto;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {

    PaymentLinkResponse createOrder(UserDto user,
                                    BookingDto booking,
                                    PaymentMethod paymentMethod) throws StripeException, RazorpayException;

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);

    PaymentLink createRazorpayPaymentLink(UserDto user,
                                          Long Amount,
                                          Long orderId) throws RazorpayException;

    String createStripePaymentLink(UserDto user,
                                   Long amount,
                                   Long orderId) throws StripeException;

    Boolean processPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException;

}
