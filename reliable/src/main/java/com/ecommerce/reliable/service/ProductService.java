package com.ecommerce.reliable.service;

import com.ecommerce.reliable.exceptions.ApiException;
import com.ecommerce.reliable.exceptions.ResourceNotFoundException;
import com.ecommerce.reliable.model.Cart;
import com.ecommerce.reliable.model.Category;
import com.ecommerce.reliable.model.Product;
import com.ecommerce.reliable.payload.CartDto;
import com.ecommerce.reliable.payload.ProductDto;
import com.ecommerce.reliable.payload.ProductResponse;
import com.ecommerce.reliable.repository.CartRepository;
import com.ecommerce.reliable.repository.CategoryRepository;
import com.ecommerce.reliable.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService implements ProductInterface {
    private ProductRepository productRepository;
    private ModelMapper modelMapper;
    private CategoryRepository categoryRepository;
    private FileServiceImpl fileServiceImpl;
    @Value("${reliable.image}")
    private String path;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CartServiceImpl cartService;


    public ProductService(ProductRepository productRepository, ModelMapper modelMapper, CategoryRepository categoryRepository,FileServiceImpl fileServiceImpl) {
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
        this.categoryRepository = categoryRepository;
        this.fileServiceImpl=fileServiceImpl;
    }

    @Override
    public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String orderBy) {
        Sort sortAndOrderBy=orderBy.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageDetails= PageRequest.of(pageNumber,pageSize,sortAndOrderBy);
        Page<Product> pageProducts=productRepository.findAll(pageDetails);
        List<Product> products=pageProducts.getContent();
        if(products.isEmpty()){
            throw new ApiException("products is empty{ 0 products exists}");
        }
        List<ProductDto> productDto = products.stream().map(p -> modelMapper.map(p, ProductDto.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDto);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
        return productResponse;

    }

    @Override
    public ProductDto addProduct(ProductDto productDto, Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("category", "categoryId", categoryId));
        String image="asdf.jpg";
        boolean isProductNotPresent=true;

        List<Product> products=category.getProducts();
        for(Product value:products){
            if(value.getProductName().equals(productDto.getProductName())){
                isProductNotPresent=false;
                break;
            }
        }
        if(isProductNotPresent){
            Product product = modelMapper.map(productDto, Product.class);
            product.setCategory(category);
            product.setImage(image);
            Product savedProduct = productRepository.save(product);
            return modelMapper.map(savedProduct, ProductDto.class);
        }
        else{
            throw new ApiException("product is already present");
        }

    }

    @Override
    public ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String orderBy) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("category", "categoryId", categoryId));
        Sort sortAndOrderBy=orderBy.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageDetails= PageRequest.of(pageNumber,pageSize,sortAndOrderBy);
        Page<Product> pageProducts=productRepository.findByCategory(category,pageDetails);
        List<Product> products=pageProducts.getContent();
        if(products.isEmpty()){
            throw new ApiException("products with category"+category.getCategoryName()+"not present");
        }
        List<ProductDto> productDto = products.stream().map(p -> modelMapper.map(p, ProductDto.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDto);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
        return productResponse;
    }

    @Override
    public ProductResponse getProductsByKey(String key, Integer pageNumber, Integer pageSize, String sortBy, String orderBy) {
        Sort sortAndOrderBy=orderBy.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageDetails= PageRequest.of(pageNumber,pageSize,sortAndOrderBy);
        Page<Product> pageProducts=productRepository.findByProductNameLikeIgnoreCase('%' + key + '%',pageDetails);
        List<Product> products=pageProducts.getContent();
      if(products.isEmpty()){
          throw new ApiException("products with keyword"+key+"not present");
      }

        List<ProductDto> productDto = products.stream().map(p -> modelMapper.map(p, ProductDto.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDto);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
        return productResponse;
    }

    @Override
    public ProductDto updateProduct(Long productId, ProductDto productDto) {
        Product existingProduct = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product", "productId", productId));
        existingProduct.setProductName(productDto.getProductName());
        existingProduct.setDescription(productDto.getDescription());
        existingProduct.setQuantity(productDto.getQuantity());
        existingProduct.setPrice(productDto.getPrice());
        existingProduct.setDiscount(productDto.getDiscount());
        existingProduct.setSpecialDiscount(productDto.getSpecialDiscount());
        Product updatedProduct = productRepository.save(existingProduct);

        List<Cart> carts=cartRepository.findCartByProductId(productId);
        List<CartDto> cartDtos=carts.stream().map(cart -> {
            CartDto cartDto=modelMapper.map(cart, CartDto.class);
            List<ProductDto> productDtos=cart.getCartItems().stream()
                    .map(p->modelMapper.map(p.getProduct(), ProductDto.class)).toList();
            cartDto.setProducts(productDtos);
            return cartDto;
        }).toList();
        cartDtos.forEach(cart->cartService.updateProductInCarts(cart.getCartId(),productId));
        return modelMapper.map(updatedProduct, ProductDto.class);
    }

    @Override
    public ProductDto deleteProduct(Long productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product","productId",productId));
        List<Cart> carts=cartRepository.findCartByProductId(productId);
        carts.forEach(cart -> {
            cartService.deleteProductFromCart(cart.getCartId(),productId);
        });
        productRepository.delete(product);

        return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto updateImage(Long productId, MultipartFile image) throws IOException {
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product","productId",productId));

        String fileName=fileServiceImpl.uploadImage(path,image);
        product.setImage(fileName);
        Product updatedProduct=productRepository.save(product);
        return modelMapper.map(product, ProductDto.class);
    }


}

