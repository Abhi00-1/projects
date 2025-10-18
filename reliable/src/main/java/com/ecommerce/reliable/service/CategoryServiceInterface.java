package com.ecommerce.reliable.service;

import com.ecommerce.reliable.model.Category;
import com.ecommerce.reliable.payload.CategoryDto;
import com.ecommerce.reliable.payload.CategoryResponse;


import java.util.List;

public interface CategoryServiceInterface {
   CategoryResponse getAllCategories(Integer pageNumber,Integer pageSize,String sortBy,String orderBy);
    CategoryDto createCategory(CategoryDto categoryDto);
    CategoryDto updateCategory(CategoryDto categoryDto,Long categoryId);
    CategoryDto deleteCategory(Long categoryId);


}
