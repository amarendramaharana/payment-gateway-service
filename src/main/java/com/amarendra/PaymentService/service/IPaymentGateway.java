package com.amarendra.PaymentService.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;

public interface IPaymentGateway {
    String generatePaymentLink(Long amount, String orderId, String name, String email, String phNumber) throws RazorpayException;
}
