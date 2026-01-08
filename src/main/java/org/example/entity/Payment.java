package org.example.entity;

import lombok.*;
import org.example.enums.PayType;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Payment {
    private int  id;
    private Long amount;
    private PayType paytype;
    private int  studentId;
}
