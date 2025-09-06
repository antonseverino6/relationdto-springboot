package com.example.relationDto.dto.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderListDTO {
    private Long id;
    private String productName;
    private Integer quantity;
    private Double price;
    private String status;
}
