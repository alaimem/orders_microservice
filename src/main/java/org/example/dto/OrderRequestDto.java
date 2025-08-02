package org.example.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.example.domain.OrderStatus;
import org.example.domain.PaymentMode;
import org.example.domain.TransferMode;

import java.time.LocalTime;

@Data
public class OrderRequestDto {


    private Long restaurantId;
    private Long customerId;
    private Long courrierId;
    private LocalTime dueTime;
    private Double promo;

    //@Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    // @Enumerated(EnumType.STRING)
    private TransferMode transferMode;

    //@Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
}
