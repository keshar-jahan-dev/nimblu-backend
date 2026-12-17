
package com.nimblu.catalog.service;

import java.util.List;

import com.nimblu.catalog.dto.request.CategoryRequestDto;
import com.nimblu.catalog.dto.response.CategoryResponseDto;

public interface CategoryService {

    CategoryResponseDto createCategory(CategoryRequestDto request);

    CategoryResponseDto getCategoryByCode(String categoryCode);

    List<CategoryResponseDto> getAllCategories();
    
    
    List<CategoryResponseDto> getPublicCategories();

    CategoryResponseDto updateCategory(String categoryCode, CategoryRequestDto request);

    void deactivateCategory(String categoryCode);
}
