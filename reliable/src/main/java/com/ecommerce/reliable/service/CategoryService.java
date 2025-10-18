package com.ecommerce.reliable.service;

import com.ecommerce.reliable.exceptions.ApiException;
import com.ecommerce.reliable.exceptions.ResourceNotFoundException;
import com.ecommerce.reliable.model.Category;
import com.ecommerce.reliable.payload.CategoryDto;
import com.ecommerce.reliable.payload.CategoryResponse;

import com.ecommerce.reliable.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;

@Service
public class CategoryService implements CategoryServiceInterface {

    private CategoryRepository categoryRepository;
    private ModelMapper modelMapper;

    public CategoryService(CategoryRepository categoryRepository,ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper=modelMapper;
    }



    @Override
    public CategoryResponse getAllCategories(Integer pageNumber,Integer pageSize,String sortBy,String orderBy) {
        Sort sortByAndOrder= orderBy.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageDetails= PageRequest.of(pageNumber,pageSize,sortByAndOrder);
        Page<Category> categoryPage=categoryRepository.findAll(pageDetails);
       List<Category> categories=categoryPage.getContent();
        if(categories.isEmpty()){
            throw new ApiException("Categories is empty{ 0 categories exists}");
        }
        List<CategoryDto> categoryDtos=categories.stream()
                .map(category -> modelMapper.map(category, CategoryDto.class))
                .toList();
        CategoryResponse categoryResponse=new CategoryResponse();
        categoryResponse.setContent(categoryDtos);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());

        return categoryResponse;
    }

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category=modelMapper.map(categoryDto, Category.class);
    Category existingCategory=categoryRepository.findByCategoryName(category.getCategoryName());
    if(existingCategory!=null){
        throw new ApiException("categoryName with "+category.getCategoryName()+" already exists");
    }
    Category savedCategory=   categoryRepository.save(category);

        return modelMapper.map(savedCategory, CategoryDto.class);

    }

    public CategoryDto deleteCategory(Long categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));

            categoryRepository.deleteById(categoryId);

        return modelMapper.map(category, CategoryDto.class);
    }

    public CategoryDto updateCategory(CategoryDto categoryDto,Long categoryId) {
        Category existingCategory=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));
        existingCategory.setCategoryName(categoryDto.getCategoryName());
       Category savedCategory= categoryRepository.save(existingCategory);
       return  modelMapper.map(savedCategory, CategoryDto.class);
    }
}
