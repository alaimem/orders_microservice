package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.Item;
import org.example.domain.Order;
import org.example.domain.OrderRepository;

import org.example.dto.*;
import org.example.exception.ItemNotFoundException;
import org.example.exception.OrderNotFoundException;
import org.modelmapper.ModelMapper;
import org.example.dto.OrderRequestDto;
import org.example.dto.OrderResponseDto;
import org.example.domain.OrderRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service("orderService")
@RequiredArgsConstructor
@Transactional(readOnly = true)

public class OrderServiceImpl implements OrderService{
    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public OrderResponseDto save(OrderRequestDto supplierRequestDto) {
        Order order = modelMapper.map(supplierRequestDto, Order.class);

        return convertToDto(orderRepository.save(order));
    }

    @Override
    public List<OrderResponseDto> findAll() {
        return orderRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponseDto findById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
        return convertToDto(order);
    }

    @Override
    @Transactional
    public OrderResponseDto update(Long id, OrderRequestDto requestDto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        modelMapper.map(requestDto, order);
        return convertToDto(orderRepository.save(order));
    }
    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException(id);
        }
        orderRepository.deleteById(id);
    }

    /*
Для конвертации в ДТО используем библиотеку modelMapper, подключаем ее через maven, файл pom
 */
    private OrderResponseDto convertToDto(Order order) {
        OrderResponseDto dto = modelMapper.map(order, OrderResponseDto.class);

        return dto;
    }
}
