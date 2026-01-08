package org.example.dto;

import org.example.enums.PayType;

public record StudentPaymentDTO(
         int  id,
         Long amount,
         PayType paytype,
         int  studentId
) {
}
