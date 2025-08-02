package org.example.service;

import org.example.dto.ItemRequestDto;
import org.example.dto.ItemResponseDto;
import org.example.dto.OrderRequestDto;
import org.example.dto.OrderResponseDto;

import java.util.List;

public interface ItemService {
    ItemResponseDto save(ItemRequestDto requestDto);
    List<ItemResponseDto> findAll();
    ItemResponseDto findById(Long id);
    ItemResponseDto update(Long id, ItemRequestDto requestDto);
    void deleteById(Long id);
}
