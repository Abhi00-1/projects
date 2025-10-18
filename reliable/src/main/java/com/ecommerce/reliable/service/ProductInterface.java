package com.ecommerce.reliable.service;

import com.ecommerce.reliable.payload.ProductDto;
import com.ecommerce.reliable.payload.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductInterface {
    ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String orderBy);
ProductDto addProduct(ProductDto productDto, Long categoryId);

    ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String orderBy);

    ProductResponse getProductsByKey(String key, Integer pageNumber, Integer pageSize, String sortBy, String orderBy);

    ProductDto updateProduct(Long productId,ProductDto productDto);

    ProductDto deleteProduct(Long productId);

    ProductDto updateImage(Long productId, MultipartFile file) throws IOException;
}
