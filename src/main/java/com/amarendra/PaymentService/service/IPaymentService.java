package com.amarendra.PaymentService.service;

import com.razorpay.RazorpayException;

public interface IPaymentService {
    String generatePaymentLink(Long amount,String orderId,String name,String email,String phNumber) throws RazorpayException;
}
