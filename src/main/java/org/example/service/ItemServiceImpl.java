package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.Item;
import org.example.domain.Order;
import org.example.domain.OrderRepository;
import org.example.dto.OrderRequestDto;
import org.example.dto.OrderResponseDto;
import org.example.exception.ItemNotFoundException;
import org.example.exception.OrderNotFoundException;
import org.example.exception.SupplierNotFoundException;
import org.modelmapper.ModelMapper;
import org.example.dto.ItemRequestDto;
import org.example.dto.ItemResponseDto;
import org.example.domain.ItemRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Service("itemService")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ItemResponseDto save(ItemRequestDto requestDto) {
        Item item = modelMapper.map(requestDto, Item.class);

        Order order = orderRepository.findById(requestDto.getOrderId()).
                orElseThrow(() -> new OrderNotFoundException((requestDto.getOrderId())));
        item.setOrder(order);

        return convertToDto(itemRepository.save(item));
    }

    public List<ItemResponseDto> findAll() {
        return itemRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public ItemResponseDto findById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
        return convertToDto(item);
    }
    @Override
    @Transactional
    public ItemResponseDto update(Long id, ItemRequestDto requestDto) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));

        modelMapper.map(requestDto, item);
        return convertToDto(itemRepository.save(item));
    }
    public void deleteById(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        itemRepository.deleteById(id);
    }
    /*
Для конвертации в ДТО используем библиотеку modelMapper, подключаем ее через maven, файл pom
 */
    private ItemResponseDto convertToDto(Item item) {
        ItemResponseDto dto = modelMapper.map(item, ItemResponseDto.class);
//        if (book.getBorrower() != null) {
//            dto.setBorrowerUsername(book.getBorrower().getUsername());
//        }
        return dto;
    }
}

//@Override
//@Transactional
//public BookResponseDto save(BookRequestDto requestDto) {
//    Book book = modelMapper.map(requestDto, Book.class);
//    book.setAvailable(true);
//    return convertToDto(bookRepository.save(book));
//}