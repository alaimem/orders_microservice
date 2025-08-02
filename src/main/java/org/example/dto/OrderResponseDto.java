package org.example.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import org.example.domain.Item;
import lombok.Data;
import org.example.domain.OrderStatus;
import org.example.domain.PaymentMode;
import org.example.domain.TransferMode;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrderResponseDto {
    private Long id;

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


    private List<Item> items = new ArrayList<>();
}
