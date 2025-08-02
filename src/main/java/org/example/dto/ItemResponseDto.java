package org.example.dto;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.Order;


@Data

public class ItemResponseDto {
    private Long id;
    private String name;
    private Integer price;

}
