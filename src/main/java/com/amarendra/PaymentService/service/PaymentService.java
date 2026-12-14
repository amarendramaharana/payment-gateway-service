package com.amarendra.PaymentService.service;

import com.amarendra.PaymentService.strategy.PaymentGatewayStrategy;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService{
    @Autowired
    private PaymentGatewayStrategy paymentGatewayStrategy;

    @Override
    public String generatePaymentLink(Long amount, String orderId, String name, String email, String phNumber) throws RazorpayException {
        IPaymentGateway paymentGateway = paymentGatewayStrategy.getPaymentGateway();
        return String.valueOf(paymentGateway.generatePaymentLink(amount, orderId, name, email, phNumber));
    }
}
