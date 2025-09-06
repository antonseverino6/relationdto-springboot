package com.example.relationDto.service.impl;

import com.example.relationDto.dto.order.OrderDetailDTO;
import com.example.relationDto.dto.order.OrderRequestDTO;
import com.example.relationDto.model.Order;
import com.example.relationDto.repository.OrderRepository;
import com.example.relationDto.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private OrderDetailDTO mapToDTO(Order order) {
        return OrderDetailDTO.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus())
                .userName(order.getUser().getName())
                .build();
    }

    private Order mapToEntity(OrderRequestDTO orderRequestDTO) {
        return Order.builder()
                .productName(orderRequestDTO.getProductName())
                .quantity(orderRequestDTO.getQuantity())
                .price(orderRequestDTO.getPrice())
                .status(orderRequestDTO.getStatus())
                .user(orderRequestDTO.getUser())
                .build();
    }


    @Override
    public OrderDetailDTO create(OrderRequestDTO orderRequestDTO) {
        Order order = mapToEntity(orderRequestDTO);
        Order savedOrder = orderRepository.save(order);
        return mapToDTO(savedOrder);
    }

    @Override
    public List<OrderDetailDTO> findAll() {
        return orderRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public OrderDetailDTO findById(long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        return mapToDTO(order);
    }

    @Override
    public OrderDetailDTO update(long id, OrderRequestDTO orderRequestDTO) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        order.setProductName(orderRequestDTO.getProductName());
        order.setQuantity(orderRequestDTO.getQuantity());
        order.setQuantity(orderRequestDTO.getQuantity());
        order.setPrice(orderRequestDTO.getPrice());
        order.setStatus(orderRequestDTO.getStatus());

        Order savedOrder = orderRepository.save(order);

        return mapToDTO(savedOrder);
    }

    @Override
    public void delete(long id) {
        if (!orderRepository.existsById(id))
            throw new RuntimeException("Order not found");

        orderRepository.deleteById(id);
    }
}
