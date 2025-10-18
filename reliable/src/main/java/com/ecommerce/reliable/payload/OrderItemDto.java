package com.ecommerce.reliable.payload;

import com.ecommerce.reliable.model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    private Long orderItemId;
    private Product product;
    private Integer quantity;
    private double discount;
    private double orderedProductPrice;
}
