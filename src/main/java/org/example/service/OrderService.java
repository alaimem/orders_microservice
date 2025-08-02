package org.example.service;

import org.example.dto.OrderRequestDto;
import org.example.dto.OrderResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto save(OrderRequestDto orderRequestDto);
    List<OrderResponseDto> findAll();
    OrderResponseDto findById(Long id);
    OrderResponseDto update(Long id, OrderRequestDto requestDto);
    void deleteById(Long id);
}
