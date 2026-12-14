package com.amarendra.PaymentService.controller;

import com.amarendra.PaymentService.dto.PaymentRequestDto;
import com.amarendra.PaymentService.dto.PaymentResponseDto;
import com.amarendra.PaymentService.service.IPaymentService;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private IPaymentService paymentService;

    @PostMapping
    public PaymentResponseDto generatePaymentLink(@RequestBody PaymentRequestDto paymentRequestDto) throws RazorpayException {
        String paymentLink = paymentService.generatePaymentLink(paymentRequestDto.getAmount(), paymentRequestDto.getOrderId(), paymentRequestDto.getName(), paymentRequestDto.getEmail(), paymentRequestDto.getPhNumber());
        PaymentResponseDto paymentResponseDto = new PaymentResponseDto();
        paymentResponseDto.setPaymentLink(paymentLink);
        return paymentResponseDto;
    }
}
