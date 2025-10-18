package com.ecommerce.reliable.controller;

import com.ecommerce.reliable.model.Cart;
import com.ecommerce.reliable.payload.CartDto;

import com.ecommerce.reliable.repository.CartRepository;
import com.ecommerce.reliable.service.CartServiceImpl;
import com.ecommerce.reliable.util.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CartController {
@Autowired
    private CartServiceImpl cartServiceImpl;
@Autowired
private CartRepository cartRepository;
@Autowired
private AuthUtil authUtil;

    @PostMapping("/carts/products/{productId}/quantity/{quantity}")
    public ResponseEntity<CartDto> addProductToCart(@PathVariable Long productId,
                                                    @PathVariable Integer quantity){
        CartDto cartDto=cartServiceImpl.addProductToCart(productId,quantity);
        return new ResponseEntity<CartDto>(cartDto, HttpStatus.CREATED);
    }

    @GetMapping("/carts")
    public ResponseEntity<List<CartDto>> getCarts(){
        List<CartDto> cartDtos=cartServiceImpl.getAllCarts();
        return new ResponseEntity<>(cartDtos,HttpStatus.FOUND);
    }
    @GetMapping("/carts/users/cart")
    public ResponseEntity<CartDto> getCardById(){
        String emailId=authUtil.loggedInEmail();
        Cart cart=cartRepository.findCartByEmail(emailId);
        Long cartId= cart.getCartId();

        CartDto cartDto=cartServiceImpl.getCart(emailId,cartId);
        return new ResponseEntity<>(cartDto,HttpStatus.OK);

    }
    @PutMapping("/cart/products/{productId}/quantity/{operation}")
    public ResponseEntity<CartDto> updateCartProduct(@PathVariable Long productId,
                                                     @PathVariable String operation){
     CartDto cartDto=   cartServiceImpl.updateProductQuantityInCart(productId,
                operation.equalsIgnoreCase("delete")?-1:1);
     return new ResponseEntity<>(cartDto,HttpStatus.OK);
    }

    @DeleteMapping("/carts/{cartId}/product/{productId}")
    public ResponseEntity<String> deleteProductFromCart(@PathVariable Long cartId,
                                                        @PathVariable Long productId){
        String status=cartServiceImpl.deleteProductFromCart(cartId,productId);
        return new ResponseEntity<>(status,HttpStatus.OK);
    }
}
