package com.example.relationDto.dto.order;

import com.example.relationDto.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDTO {
    private String productName;
    private Integer quantity;
    private Double price;
    private String status;
    private User user;
}
