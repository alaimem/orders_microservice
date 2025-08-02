package org.example.web;

import lombok.RequiredArgsConstructor;
import org.example.dto.ItemRequestDto;
import org.example.dto.ItemResponseDto;
import org.example.dto.OrderRequestDto;
import org.example.dto.OrderResponseDto;
import org.example.service.ItemService;
import org.example.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor

public class AdminController {
    private final ItemService itemService;
    private final OrderService orderService;

    // CRUD методы по товарам
    @PostMapping("/addItem")
    public ResponseEntity<ItemResponseDto> addItem(@RequestBody ItemRequestDto requestDto) {
        return ResponseEntity.ok(itemService.save(requestDto));
    }
    @GetMapping("/getAllItems")
    public ResponseEntity<List<ItemResponseDto>> getAllItems() {
        return ResponseEntity.ok(itemService.findAll());
    }
    @GetMapping("/getItemById/{id}")
    public ResponseEntity<ItemResponseDto> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.findById(id));
    }
    @PutMapping("updateItem/{id}")
    public ResponseEntity<ItemResponseDto> updateItem(
            @PathVariable Long id,
            @RequestBody ItemRequestDto requestDto) {
        return ResponseEntity.ok(itemService.update(id, requestDto));
    }
    @DeleteMapping("/deleteItem/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // CRUD методы по заказам
    @PostMapping("/addOrder")
    public ResponseEntity<OrderResponseDto> addOrder(@RequestBody OrderRequestDto orderRequestDto) {
        return ResponseEntity.ok(orderService.save(orderRequestDto));
    }
    @GetMapping("/getAllOrders")
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        return ResponseEntity.ok(orderService.findAll());
    }
    @GetMapping("/getOrderById/{id}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }
    @PutMapping("updateOrder/{id}")
    public ResponseEntity<OrderResponseDto> updateOrder(
            @PathVariable Long id,
            @RequestBody OrderRequestDto requestDto) {
        return ResponseEntity.ok(orderService.update(id, requestDto));
    }
    @DeleteMapping("deleteOrder/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
