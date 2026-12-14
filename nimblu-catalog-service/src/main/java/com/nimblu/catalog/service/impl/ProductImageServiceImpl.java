package com.nimblu.catalog.service.impl;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import com.nimblu.catalog.dto.request.ProductImageRequestDto;
import com.nimblu.catalog.dto.response.ProductImageResponseDto;
import com.nimblu.catalog.entity.Product;
import com.nimblu.catalog.entity.ProductImage;
import com.nimblu.catalog.exception.ResourceNotFoundException;
import com.nimblu.catalog.repository.ProductImageRepository;
import com.nimblu.catalog.repository.ProductRepository;
import com.nimblu.catalog.service.ProductImageService;
import org.springframework.transaction.annotation.Transactional;






@Service
public class ProductImageServiceImpl implements ProductImageService 
{

	private final ProductImageRepository productImageRepository;
	private final ProductRepository productRepository;

	public ProductImageServiceImpl(
	        ProductImageRepository productImageRepository,
	        ProductRepository productRepository)
	{
	    this.productImageRepository = productImageRepository;
	    this.productRepository = productRepository;
	}
	
	
	
	@Override
	@Transactional
	public ProductImageResponseDto addProductImage(
	        UUID productId, ProductImageRequestDto request) 
	{

	    Product product = productRepository.findById(productId)
	            .orElseThrow(() -> new ResourceNotFoundException(
	                    "Product not found with ID: " + productId
	            ));

	    if (Boolean.TRUE.equals(request.isPrimaryImage())) {

	        productImageRepository
	                .findByProductIdAndPrimaryImageTrue(productId)
	                .ifPresent(existingImage -> {
	                    existingImage.setPrimaryImage(false);
	                    productImageRepository.save(existingImage);
	                });
	    }

	    ProductImage productImage = new ProductImage();

	    productImage.setProduct(product);
	    productImage.setImageUrl(request.getImageUrl());
	    productImage.setAltText(request.getAltText());
	    productImage.setDisplayOrder(
	            request.getDisplayOrder() != null
	                    ? request.getDisplayOrder() : 0
	    );
	    productImage.setPrimaryImage(request.isPrimaryImage());
	    productImage.setActive(true);

	    ProductImage savedImage = productImageRepository.save(productImage);

	    ProductImageResponseDto response = new ProductImageResponseDto();

	    response.setId(savedImage.getId());
	    response.setProductId(product.getId());
	    response.setImageUrl(savedImage.getImageUrl());
	    response.setAltText(savedImage.getAltText());
	    response.setDisplayOrder(savedImage.getDisplayOrder());
	    response.setPrimaryImage(savedImage.isPrimaryImage());
	    response.setActive(savedImage.isActive());
	    response.setCreatedAt(savedImage.getCreatedAt());
	    response.setUpdatedAt(savedImage.getUpdatedAt());

	    return response;
	}
	
	
	

	
	@Override
	@Transactional(readOnly = true)
	public List<ProductImageResponseDto> getProductImages(UUID productId) {

	    productRepository.findById(productId)
	            .orElseThrow(() -> new ResourceNotFoundException(
	                    "Product not found with ID: " + productId
	            ));

	    List<ProductImage> images = productImageRepository
	            .findByProductIdAndActiveTrueOrderByDisplayOrderAsc(productId);

	    return images.stream().map(image -> {

	        ProductImageResponseDto response = new ProductImageResponseDto();

	        response.setId(image.getId());
	        response.setProductId(productId);
	        response.setImageUrl(image.getImageUrl());
	        response.setAltText(image.getAltText());
	        response.setDisplayOrder(image.getDisplayOrder());
	        response.setPrimaryImage(image.isPrimaryImage());
	        response.setActive(image.isActive());
	        response.setCreatedAt(image.getCreatedAt());
	        response.setUpdatedAt(image.getUpdatedAt());

	        return response;

	    }).toList();
	}
	
	

	@Override
	@Transactional
	public ProductImageResponseDto updateProductImage(
	        UUID imageId, ProductImageRequestDto request) {

	    ProductImage image = productImageRepository.findById(imageId)
	            .orElseThrow(() -> new ResourceNotFoundException(
	                    "Product image not found with ID: " + imageId
	            ));

	    if (!image.isActive()) {
	        throw new IllegalArgumentException(
	                "Cannot update inactive product image: " + imageId
	        );
	    }

	    UUID productId = image.getProduct().getId();

	    if (request.isPrimaryImage()) {

	        productImageRepository
	                .findByProductIdAndPrimaryImageTrue(productId)
	                .ifPresent(existingImage -> {

	                    if (!existingImage.getId().equals(imageId)) {
	                        existingImage.setPrimaryImage(false);
	                        productImageRepository.save(existingImage);
	                    }
	                });
	    }

	    image.setImageUrl(request.getImageUrl());
	    image.setAltText(request.getAltText());

	    image.setDisplayOrder(
	            request.getDisplayOrder() != null
	                    ? request.getDisplayOrder() : 0
	    );

	    image.setPrimaryImage(request.isPrimaryImage());

	    ProductImage updatedImage = productImageRepository.save(image);

	    ProductImageResponseDto response = new ProductImageResponseDto();

	    response.setId(updatedImage.getId());
	    response.setProductId(productId);
	    response.setImageUrl(updatedImage.getImageUrl());
	    response.setAltText(updatedImage.getAltText());
	    response.setDisplayOrder(updatedImage.getDisplayOrder());
	    response.setPrimaryImage(updatedImage.isPrimaryImage());
	    response.setActive(updatedImage.isActive());
	    response.setCreatedAt(updatedImage.getCreatedAt());
	    response.setUpdatedAt(updatedImage.getUpdatedAt());

	    return response;
	}
	
	
	

	@Override
	@Transactional
	public void deactivateProductImage(UUID imageId) {

	    ProductImage image = productImageRepository.findById(imageId)
	            .orElseThrow(() -> new ResourceNotFoundException(
	                    "Product image not found with ID: " + imageId
	            ));

	    if (!image.isActive()) {
	        throw new IllegalArgumentException(
	                "Product image is already inactive: " + imageId
	        );
	    }

	    image.setActive(false);

	    // Inactive image primary image nahi rehni chahiye.
	    image.setPrimaryImage(false);

	    productImageRepository.save(image);
	}

}