package com.ecommerce.reliable.controller;

import com.ecommerce.reliable.config.AppConstants;
import com.ecommerce.reliable.model.Product;
import com.ecommerce.reliable.payload.ProductDto;
import com.ecommerce.reliable.payload.ProductResponse;
import com.ecommerce.reliable.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts(@RequestParam(name="pageNumber",required = false, defaultValue = AppConstants.pageNumber)Integer pageNumber,
                                                          @RequestParam(name="pageSize",required = false,defaultValue = AppConstants.pageSize)Integer pageSize,
                                                          @RequestParam(name="sortBy",required = false, defaultValue = AppConstants.sortProductsBy)String sortBy,
                                                          @RequestParam(name="orderBy",required = false,defaultValue = AppConstants.orderBy)String orderBy){
 ProductResponse productResponse = productService.getAllProducts(pageNumber,pageSize,sortBy,orderBy);
 return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }
    @PostMapping("/admin/{categoryId}/product")
    public ResponseEntity<ProductDto> addProduct(@Valid @RequestBody ProductDto productDto, @PathVariable Long categoryId){
        ProductDto productDto1= productService.addProduct(productDto,categoryId);
        return new ResponseEntity<>(productDto1,HttpStatus.CREATED);
    }
    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductsByCategory(@PathVariable Long categoryId,
                                                                 @RequestParam(name="pageNumber",required = false, defaultValue = AppConstants.pageNumber)Integer pageNumber,
                                                                 @RequestParam(name="pageSize",required = false,defaultValue = AppConstants.pageSize)Integer pageSize,
                                                                 @RequestParam(name="sortBy",required = false, defaultValue = AppConstants.sortProductsBy)String sortBy,
                                                                 @RequestParam(name="orderBy",required = false,defaultValue = AppConstants.orderBy)String orderBy){
        ProductResponse productResponse = productService.getProductsByCategory(categoryId,pageNumber,pageSize,sortBy,orderBy);
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }
    @GetMapping("public/products/keyword/{key}")
    public ResponseEntity<ProductResponse> getProductsByKey(@PathVariable String key,
                                                            @RequestParam(name="pageNumber",required = false, defaultValue = AppConstants.pageNumber)Integer pageNumber,
                                                            @RequestParam(name="pageSize",required = false,defaultValue = AppConstants.pageSize)Integer pageSize,
                                                            @RequestParam(name="sortBy",required = false, defaultValue = AppConstants.sortProductsBy)String sortBy,
                                                            @RequestParam(name="orderBy",required = false,defaultValue = AppConstants.orderBy)String orderBy){
        ProductResponse productResponse = productService.getProductsByKey(key,pageNumber,pageSize,sortBy,orderBy);
        return new ResponseEntity<>(productResponse, HttpStatus.FOUND);
    }
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long productId,@RequestBody ProductDto productDto){
        ProductDto productDto1= productService.updateProduct(productId,productDto);
        return new ResponseEntity<>(productDto1,HttpStatus.OK);
    }
    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDto> deleteProduct(@PathVariable Long productId){
      ProductDto productDto= productService.deleteProduct(productId);
      return new ResponseEntity<>(productDto,HttpStatus.OK);
    }
    @PutMapping("/admin/products/{productId}/image")
    public ResponseEntity<ProductDto> updateImage(@PathVariable Long productId,
                                                  @RequestParam(name="image")MultipartFile file) throws IOException {
        ProductDto productDto=productService.updateImage(productId,file);
        return new ResponseEntity<>(productDto,HttpStatus.OK);
    }
}
