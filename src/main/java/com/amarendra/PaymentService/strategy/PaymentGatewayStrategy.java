package com.amarendra.PaymentService.strategy;

import com.amarendra.PaymentService.client.RazorPayClientPaymentGateWay;
import com.amarendra.PaymentService.client.StripeClientPaymentGateWay;
import com.amarendra.PaymentService.service.IPaymentGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewayStrategy {
    @Autowired
    private RazorPayClientPaymentGateWay razorPayClientPaymentGateWay;

    @Autowired
    private StripeClientPaymentGateWay stripeClientPaymentGateWay;

    public IPaymentGateway getPaymentGateway(){
        return razorPayClientPaymentGateWay;
    }

}
