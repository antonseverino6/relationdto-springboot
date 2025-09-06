package com.example.relationDto.controller;

import com.example.relationDto.dto.order.OrderDetailDTO;
import com.example.relationDto.dto.order.OrderRequestDTO;
import com.example.relationDto.dto.user.UserDetailDTO;
import com.example.relationDto.model.Order;
import com.example.relationDto.service.impl.OrderServiceImpl;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class OrderController {

    private final OrderServiceImpl orderService;

    @Autowired
    public OrderController(OrderServiceImpl orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderDetailDTO>> findAll() {
        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping("order/{id}")
    public ResponseEntity<OrderDetailDTO> findById(@PathVariable long id) {
        try {
            return ResponseEntity.ok(orderService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/order")
    public ResponseEntity<OrderDetailDTO> create(@RequestBody OrderRequestDTO orderRequestDTO) {
        try {
            OrderDetailDTO orderDetailDTO = orderService.create(orderRequestDTO);
            URI location = URI.create("/order/" + orderDetailDTO.getId());
            return ResponseEntity.created(location).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/order/{id}")
    public ResponseEntity<OrderDetailDTO> update(@PathVariable long id, @RequestBody OrderRequestDTO orderRequestDTO) {
        try {
            return ResponseEntity.ok(orderService.update(id, orderRequestDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/order/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        try {
            orderService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
