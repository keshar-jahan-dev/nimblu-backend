package com.nimblu.catalog.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nimblu.catalog.dto.request.CategoryRequestDto;
import com.nimblu.catalog.dto.response.CategoryResponseDto;
import com.nimblu.catalog.entity.Category;
import com.nimblu.catalog.exception.ResourceAlreadyExistsException;
import com.nimblu.catalog.exception.ResourceNotFoundException;
import com.nimblu.catalog.repository.CategoryRepository;
import com.nimblu.catalog.service.CategoryService;
import org.springframework.transaction.annotation.Transactional;





@Service
public class CategoryServiceImpl implements CategoryService 
{

	
	private final CategoryRepository categoryRepository;
	
	
	// constructor 
	public CategoryServiceImpl(CategoryRepository categoryRepository)
	{
	    this.categoryRepository = categoryRepository;
	}
	
	
	

@Override
@Transactional
public CategoryResponseDto createCategory(CategoryRequestDto request) 
{

	if (categoryRepository.existsByName(request.getName())) {
	    throw new ResourceAlreadyExistsException(
	            "Category name already exists: " + request.getName()
	    );
	}

    Category category = new Category();

    category.setCategoryCode(
            "CAT-" + UUID.randomUUID().toString()
                    .substring(0, 8).toUpperCase()
    );

    category.setName(request.getName());
    category.setDescription(request.getDescription());
    category.setActive(true);

    Category savedCategory = categoryRepository.save(category);

    CategoryResponseDto response = new CategoryResponseDto();

    response.setId(savedCategory.getId());
    response.setCategoryCode(savedCategory.getCategoryCode());
    response.setName(savedCategory.getName());
    response.setDescription(savedCategory.getDescription());
    response.setActive(savedCategory.isActive());
    response.setCreatedAt(savedCategory.getCreatedAt());
    response.setUpdatedAt(savedCategory.getUpdatedAt());

    return response;
}





@Override
@Transactional(readOnly = true)
public CategoryResponseDto getCategoryByCode(String categoryCode)
{

    Category category = categoryRepository.findByCategoryCode(categoryCode)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Category not found with code: " + categoryCode
            ));

    CategoryResponseDto response = new CategoryResponseDto();

    response.setId(category.getId());
    response.setCategoryCode(category.getCategoryCode());
    response.setName(category.getName());
    response.setDescription(category.getDescription());
    response.setActive(category.isActive());
    response.setCreatedAt(category.getCreatedAt());
    response.setUpdatedAt(category.getUpdatedAt());

    return response;
}





@Override
@Transactional(readOnly = true)
public List<CategoryResponseDto> getAllCategories() {

    List<Category> categories = categoryRepository.findAll();

    return categories.stream()
            .map(category -> {

                CategoryResponseDto response = new CategoryResponseDto();

                response.setId(category.getId());
                response.setCategoryCode(category.getCategoryCode());
                response.setName(category.getName());
                response.setDescription(category.getDescription());
                response.setActive(category.isActive());
                response.setCreatedAt(category.getCreatedAt());
                response.setUpdatedAt(category.getUpdatedAt());

                return response;
            })
            .toList();
}
	
	
	
@Override
@Transactional
public CategoryResponseDto updateCategory(
        String categoryCode,
        CategoryRequestDto request) {

    Category category = categoryRepository.findByCategoryCode(categoryCode)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Category not found with code: " + categoryCode
            ));

    if (!category.getName().equalsIgnoreCase(request.getName())
            && categoryRepository.existsByName(request.getName())) {

        throw new ResourceAlreadyExistsException(
                "Category name already exists: " + request.getName()
        );
    }

    category.setName(request.getName());
    category.setDescription(request.getDescription());

    Category updatedCategory = categoryRepository.save(category);

    CategoryResponseDto response = new CategoryResponseDto();

    response.setId(updatedCategory.getId());
    response.setCategoryCode(updatedCategory.getCategoryCode());
    response.setName(updatedCategory.getName());
    response.setDescription(updatedCategory.getDescription());
    response.setActive(updatedCategory.isActive());
    response.setCreatedAt(updatedCategory.getCreatedAt());
    response.setUpdatedAt(updatedCategory.getUpdatedAt());

    return response;
}



@Override
@Transactional
public void deactivateCategory(String categoryCode) {

    Category category = categoryRepository.findByCategoryCode(categoryCode)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Category not found with code: " + categoryCode
            ));

    if (!category.isActive()) {
        throw new IllegalArgumentException(
                "Category is already inactive: " + categoryCode
        );
    }

    category.setActive(false);

    categoryRepository.save(category);
}





@Override
@Transactional(readOnly = true)
public List<CategoryResponseDto> getPublicCategories() {

    List<Category> categories = categoryRepository.findAllByActiveTrue();

    return categories.stream()
            .map(category -> {

                CategoryResponseDto response = new CategoryResponseDto();

                response.setId(category.getId());
                response.setCategoryCode(category.getCategoryCode());
                response.setName(category.getName());
                response.setDescription(category.getDescription());
                response.setActive(category.isActive());
                response.setCreatedAt(category.getCreatedAt());
                response.setUpdatedAt(category.getUpdatedAt());

                return response;
            })
            .toList();
}


}