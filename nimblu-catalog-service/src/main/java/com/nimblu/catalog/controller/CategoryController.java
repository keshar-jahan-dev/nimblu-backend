package com.nimblu.catalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.nimblu.catalog.dto.response.CategoryResponseDto;
import com.nimblu.catalog.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.nimblu.catalog.dto.request.CategoryRequestDto;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/v1/categories")
@Tag(
    name = "Category Management",
    description = "APIs for managing product categories"
)
public class CategoryController 
{

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) 
    {
        this.categoryService = categoryService;
    }
    
    
    
    
    @Operation(
    	    summary = "Create Category",
    	    description = "Creates a new product category"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "201", description = "Category created successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "409", description = "Category already exists")
    	})
    	@PostMapping
    	public ResponseEntity<CategoryResponseDto> createCategory(
    	        @Valid @RequestBody CategoryRequestDto request) {

    	    CategoryResponseDto response = categoryService.createCategory(request);

    	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
    	}
    
    
    

		@Operation(
		    summary = "Get Public Categories",
		    description = "Retrieves only active categories for the public catalogue"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "Active categories retrieved successfully")
		})
		@GetMapping
		public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
		
		    List<CategoryResponseDto> response =
		            categoryService.getPublicCategories();
		
		    return ResponseEntity.ok(response);
		}

    
    
    @Operation(
    	    summary = "Get Category By Code",
    	    description = "Retrieves a category using its unique category code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Category retrieved successfully"),
    	    @ApiResponse(responseCode = "404", description = "Category not found")
    	})
    	@GetMapping("/{categoryCode}")
    	public ResponseEntity<CategoryResponseDto> getCategoryByCode(
    	        @PathVariable String categoryCode) 
    {

    	    CategoryResponseDto response =
    	            categoryService.getCategoryByCode(categoryCode);

    	    return ResponseEntity.ok(response);
    	}

    
    
    
    @Operation(
    	    summary = "Update Category",
    	    description = "Updates an existing category using its category code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Category updated successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "404", description = "Category not found"),
    	    @ApiResponse(responseCode = "409", description = "Category name already exists")
    	})
    	@PutMapping("/{categoryCode}")
    	public ResponseEntity<CategoryResponseDto> updateCategory(
    	        @PathVariable String categoryCode,
    	        @Valid @RequestBody CategoryRequestDto request) {

    	    CategoryResponseDto response =
    	            categoryService.updateCategory(categoryCode, request);

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    @Operation(
    	    summary = "Deactivate Category",
    	    description = "Soft deletes a category by setting its active status to false"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "204", description = "Category deactivated successfully"),
    	    @ApiResponse(responseCode = "404", description = "Category not found"),
    	    @ApiResponse(responseCode = "400", description = "Category is already inactive")
    	})
    	@DeleteMapping("/{categoryCode}")
    	public ResponseEntity<Void> deactivateCategory(
    	        @PathVariable String categoryCode) {

    	    categoryService.deactivateCategory(categoryCode);

    	    return ResponseEntity.noContent().build();
    	}
    
    
    
    
    
}