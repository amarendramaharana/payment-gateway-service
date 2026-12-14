package com.amarendra.PaymentService.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("payment/webhook")
public class PaymentWebhookController{

    @PostMapping()
    public void handleRazorpayWebhook(){
        System.out.println("trigger");
    }

}
