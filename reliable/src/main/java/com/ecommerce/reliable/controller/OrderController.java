package com.ecommerce.reliable.controller;

import com.ecommerce.reliable.payload.OrderDto;
import com.ecommerce.reliable.payload.OrderRequestDto;
import com.ecommerce.reliable.service.OrderServiceImpl;
import com.ecommerce.reliable.util.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AfterDomainEventPublication;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderServiceImpl orderService;
    @Autowired
    private AuthUtil authUtil;

    @PostMapping("/order/users/payments/{paymentMethod}")
    public ResponseEntity<OrderDto> orderProducts( @PathVariable String paymentMethod,
                                                   @RequestBody OrderRequestDto orderRequestDto){
        String email=authUtil.loggedInEmail();
      OrderDto orderDto=  orderService.placeOrder(email,orderRequestDto.getAddressId()
        ,paymentMethod,orderRequestDto.getPgName(),orderRequestDto.getPgPaymentId(),
                orderRequestDto.getPgStatus(),orderRequestDto.getPgResponseMessage());
        return new ResponseEntity<>(orderDto, HttpStatus.CREATED);
    }
}
