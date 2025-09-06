package com.example.relationDto.service;

import com.example.relationDto.dto.order.OrderDetailDTO;
import com.example.relationDto.dto.order.OrderRequestDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface OrderService {
    OrderDetailDTO create(OrderRequestDTO orderRequestDTO);
    List<OrderDetailDTO> findAll();
    OrderDetailDTO findById(long id);
    OrderDetailDTO update(long id, OrderRequestDTO orderRequestDTO);
    void delete(long id);
}
