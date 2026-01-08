package org.example.dto;

import org.example.enums.PayType;

public record AddPaymentDto(
        int id,
        Long amount,
        PayType payType,
        int studentId
) {
}
