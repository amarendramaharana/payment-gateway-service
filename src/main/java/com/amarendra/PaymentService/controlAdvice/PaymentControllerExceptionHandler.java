package com.amarendra.PaymentService.controlAdvice;

import com.amarendra.PaymentService.common.ErrorResponse;
import com.razorpay.RazorpayException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class PaymentControllerExceptionHandler {
    @ExceptionHandler(RazorpayException.class)
    public ResponseEntity<ErrorResponse> handleRazorPayException(RazorpayException e) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode("PAYMENT_FAILED");
        errorResponse.setMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.OK).body(errorResponse);
    }
}
