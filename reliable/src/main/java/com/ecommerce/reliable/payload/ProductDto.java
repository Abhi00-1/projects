package com.ecommerce.reliable.payload;

import com.ecommerce.reliable.model.Category;

public class ProductDto {
    private Long productId;
    private String productName;
    private String image;
    private String description;
    private Integer quantity;
    private Category category;
    private double price;
    private double discount;
    private double specialDiscount;

    public ProductDto() {
    }

    public ProductDto(Category category, String description, double discount, String image, double price, String productName, Integer quantity, double specialDiscount) {
        this.category = category;
        this.description = description;
        this.discount = discount;
        this.image = image;
        this.price = price;
        this.productName = productName;
        this.quantity = quantity;
        this.specialDiscount = specialDiscount;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getSpecialDiscount() {
        return specialDiscount;
    }

    public void setSpecialDiscount(double specialDiscount) {
        this.specialDiscount = specialDiscount;
    }
}
