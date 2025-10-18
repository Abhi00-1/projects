package com.ecommerce.reliable.service;

import com.ecommerce.reliable.payload.OrderDto;
import jakarta.transaction.Transactional;

public interface OrderServiceInterface {
    @Transactional
    OrderDto placeOrder(String email, Long addressId, String paymentMethod, String pgName, String pgPaymentId, String pgStatus, String pgResponseMessage);
}
