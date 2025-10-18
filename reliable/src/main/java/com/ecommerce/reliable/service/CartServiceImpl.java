package com.ecommerce.reliable.service;

import com.ecommerce.reliable.exceptions.ApiException;
import com.ecommerce.reliable.exceptions.ResourceNotFoundException;
import com.ecommerce.reliable.model.Cart;
import com.ecommerce.reliable.model.CartItem;
import com.ecommerce.reliable.model.Product;
import com.ecommerce.reliable.payload.CartDto;
import com.ecommerce.reliable.payload.ProductDto;
import com.ecommerce.reliable.repository.CartItemRepository;
import com.ecommerce.reliable.repository.CartRepository;
import com.ecommerce.reliable.repository.ProductRepository;
import com.ecommerce.reliable.repository.UserRepository;
import com.ecommerce.reliable.util.AuthUtil;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private AuthUtil authUtil;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserRepository userRepository;

    @Override
    public CartDto addProductToCart(Long productId, Integer quantity) {
        Cart cart = createCart();
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product", "productId", productId));
        CartItem cartItem = cartItemRepository.findCartItemByProductIdAndCartId(cart.getCartId(), productId);
        if (cartItem != null) {
            throw new ApiException("product is already exists in cart");
        }
        if (product.getQuantity() == 0) {
            throw new ApiException("product is not available");
        }
        if (product.getQuantity() < quantity) {
            throw new ApiException("Please, make an order of the " + product.getProductName() + "less than or equal to the quantity " + product.getQuantity());
        }
        CartItem newCartItem = new CartItem();
        newCartItem.setProduct(product);
        newCartItem.setCart(cart);
        newCartItem.setQuantity(quantity);
        newCartItem.setDiscount(product.getDiscount());
        newCartItem.setProductPrice(product.getSpecialDiscount());

        cartItemRepository.save(newCartItem);

        product.setQuantity(product.getQuantity());

        cart.setTotalPrice(cart.getTotalPrice() + (product.getSpecialDiscount() * quantity));
        cartRepository.save(cart);
        CartDto cartDto = modelMapper.map(cart, CartDto.class);
        List<CartItem> cartItems = cart.getCartItems();
        Stream<ProductDto> productDtoStream = cartItems.stream().map(i -> {
            ProductDto map = modelMapper.map(i.getProduct(), ProductDto.class);
            map.setQuantity(i.getQuantity());
            return map;
        });
        cartDto.setProducts(productDtoStream.toList());
        return cartDto;
    }

    @Override
    public List<CartDto> getAllCarts() {
        List<Cart> carts = cartRepository.findAll();

        if (carts.isEmpty()) {
            throw new ApiException("No cart exists");
        }

        List<CartDto> cartDTOs = carts.stream().map(cart -> {
            CartDto cartDTO = modelMapper.map(cart, CartDto.class);

            List<ProductDto> products = cart.getCartItems().stream().map(cartItem -> {
                ProductDto productDto = modelMapper.map(cartItem.getProduct(), ProductDto.class);
                productDto.setQuantity(cartItem.getQuantity()); // Set the quantity from CartItem
                return productDto;
            }).collect(Collectors.toList());


            cartDTO.setProducts(products);

            return cartDTO;

        }).collect(Collectors.toList());

        return cartDTOs;
    }

    @Override
    public CartDto getCart(String emailId, Long cartId) {

        Cart cart=cartRepository.findCartByEmailAndCartId(emailId,cartId);
        if(cart==null){
            throw new  ResourceNotFoundException("cart","cartId",cartId);
        }
        CartDto cartDto=modelMapper.map(cart,CartDto.class);
        cart.getCartItems().forEach(c->c.getProduct().setQuantity(c.getQuantity()));
        List<ProductDto> products=cart.getCartItems().stream().map(
                p->modelMapper.map(p.getProduct(), ProductDto.class)

        ).toList();
        cartDto.setProducts(products);
        return cartDto;
    }

    @Transactional
    @Override

    public CartDto updateProductQuantityInCart(Long productId, Integer quantity) {
        String email = authUtil.loggedInEmail();
        Cart userCart = cartRepository.findCartByEmail(email);
        Long cartId = userCart.getCartId();
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("cart", "cartId", cartId));
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product", "productId", productId));
        if (product.getQuantity() == 0) {
            throw new ApiException("product is not available");
        }
        if (product.getQuantity() < quantity) {
            throw new ApiException("Please, make an order of the " + product.getProductName() + "less than or equal to the quantity " + product.getQuantity());
        }
        CartItem cartItem = cartItemRepository.findCartItemByProductIdAndCartId(cartId, productId);
        if (cartItem == null) {
            throw new ApiException("Product " + product.getProductName() + " does not exist in cart");
        }

        int newQuantity = cartItem.getQuantity() + quantity;
        if (newQuantity < 0) {
            throw new ApiException("The resulting quantity cannot be negative");
        }
        if (newQuantity == 0) {
            deleteProductFromCart(cartId, productId);
        }
        else{
        cartItem.setProductPrice(product.getSpecialDiscount());
        cartItem.setQuantity(cartItem.getQuantity() + quantity);
        cartItem.setDiscount(product.getDiscount());
        cart.setTotalPrice(cart.getTotalPrice() + (cartItem.getProductPrice() * quantity));
        cartRepository.save(cart);
    }
        CartItem updatedItem=cartItemRepository.save(cartItem);
        if(updatedItem.getQuantity()==0){
            cartItemRepository.deleteById(updatedItem.getCartItemId());
        }
        CartDto cartDto=modelMapper.map(cart,CartDto.class);
        List<CartItem> cartItems=cart.getCartItems();
        Stream<ProductDto> productDtoStream = cartItems.stream().map(i -> {
            ProductDto map = modelMapper.map(i.getProduct(), ProductDto.class);
            map.setQuantity(i.getQuantity());
            return map;
        });
        cartDto.setProducts(productDtoStream.toList());

        return cartDto;
    }

    @Transactional
    @Override
    public String deleteProductFromCart(Long cartId, Long productId) {
        Cart cart=cartRepository.findById(cartId).orElseThrow(()->new ResourceNotFoundException("cart","cartId",cartId));
        CartItem cartItem=cartItemRepository.findCartItemByProductIdAndCartId(cartId,productId);
        if(cartItem==null){
            throw new ResourceNotFoundException("Product" ,"productId",productId
                    );
        }
        cart.setTotalPrice(cart.getTotalPrice()-(cartItem.getProductPrice()* cartItem.getQuantity()));
        cartItemRepository.deleteCartItemByProductIdAndCardId(cartId,productId);
        return "Product "+cartItem.getProduct()+ " removed from the cart !!!";
    }

    @Override
    public void updateProductInCarts(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("cart", "cartId", cartId));
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product", "productId", productId));
        CartItem cartItem=cartItemRepository.findCartItemByProductIdAndCartId(cartId,productId);
        if(cartItem==null){
            throw new ApiException("Product"+product.getProductName()+" not available in cart");
        }
        double cartPrice=cart.getTotalPrice()-(cartItem.getProductPrice()*cartItem.getQuantity());
        cartItem.setProductPrice(product.getSpecialDiscount());
        cart.setTotalPrice(cartPrice+cartItem.getProductPrice()*cartItem.getQuantity());
        cartItem=cartItemRepository.save(cartItem);

    }

    private Cart createCart() {
        Cart userCart = cartRepository.findCartByEmail(authUtil.loggedInEmail());
        if (userCart != null)
            return userCart;
        Cart cart = new Cart();
        cart.setTotalPrice(0.00);
        cart.setUser(authUtil.loggedInUser());
        Cart newCart = cartRepository.save(cart);
        return newCart;
    }

}
