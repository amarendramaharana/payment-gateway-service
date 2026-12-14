package com.amarendra.PaymentService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDto {
    private Long amount;
    private String orderId;
    private String name;
    private String phNumber;
    private String email;

}
