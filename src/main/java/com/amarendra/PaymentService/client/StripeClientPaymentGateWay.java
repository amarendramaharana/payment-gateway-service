package com.amarendra.PaymentService.client;

import com.amarendra.PaymentService.service.IPaymentGateway;
import org.springframework.stereotype.Component;

@Component
public class StripeClientPaymentGateWay implements IPaymentGateway {
    @Override
    public String generatePaymentLink(Long amount, String orderId, String name, String email, String phNumber) {
        return "";
    }
}
