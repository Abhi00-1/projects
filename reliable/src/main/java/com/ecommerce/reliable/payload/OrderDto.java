package com.ecommerce.reliable.payload;

import com.ecommerce.reliable.model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
    private Long orderId;
    private String email;
    private List<OrderItemDto> oderItem=new ArrayList<>();
    private LocalDate orderDate;

    private PaymentDto payment;
    private Double totalAmount;
    private String orderStatus;
    private Long addressId;
}
