package com.ecommerce.reliable.controller;

import com.ecommerce.reliable.config.AppConstants;
import com.ecommerce.reliable.payload.CategoryDto;
import com.ecommerce.reliable.payload.CategoryResponse;

import com.ecommerce.reliable.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CategoryController {

   private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
@Tag(name="Category APIs",description = "APIs for managing categories")
@Operation(summary = "get all categories",description = "all categories")
@ApiResponses({
        @ApiResponse(responseCode = "200",description = "categories fetched successfully"),
        @ApiResponse(responseCode = "400",description = "Invalid call",content = @Content)
})
    @GetMapping("/public/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(
            @RequestParam(name="pageNumber", defaultValue=AppConstants.pageNumber,required = false) Integer pageNumber,
            @RequestParam(name="pageSize", defaultValue=AppConstants.pageSize,required = false) Integer pageSize,
            @RequestParam(name="sortBy",defaultValue=AppConstants.sortBy,required = false) String sortBy,
            @RequestParam(name="orderBy",defaultValue=AppConstants.orderBy,required = false) String orderBy
    ){
        CategoryResponse categories=categoryService.getAllCategories(pageNumber,pageSize,sortBy,orderBy);
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }
    @PostMapping("/admin/category")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto){
        CategoryDto savedCategoey=categoryService.createCategory(categoryDto);
        return  new ResponseEntity<>(savedCategoey,HttpStatus.CREATED);
    }
    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDto> deleteCategory(@Parameter(description = "category id to be deleted") @PathVariable Long categoryId){

           CategoryDto deleteCategoryDto =categoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(deleteCategoryDto, HttpStatus.OK);



    }
    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto categoryDto, @PathVariable Long categoryId){

            CategoryDto updatedCategoryDto=categoryService.updateCategory(categoryDto,categoryId);
            return new ResponseEntity<>(updatedCategoryDto, HttpStatus.OK);

    }
}
