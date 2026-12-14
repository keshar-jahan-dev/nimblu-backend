package com.nimblu.catalog.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nimblu.catalog.dto.request.ProductSpecificationRequestDto;
import com.nimblu.catalog.dto.response.ProductSpecificationResponseDto;
import com.nimblu.catalog.entity.Product;
import com.nimblu.catalog.entity.ProductSpecification;
import com.nimblu.catalog.exception.ResourceNotFoundException;
import com.nimblu.catalog.repository.ProductRepository;
import com.nimblu.catalog.repository.ProductSpecificationRepository;
import com.nimblu.catalog.service.ProductSpecificationService;

@Service
public class ProductSpecificationServiceImpl implements ProductSpecificationService 
{

    private final ProductSpecificationRepository productSpecificationRepository;
    private final ProductRepository productRepository;

    public ProductSpecificationServiceImpl(
            ProductSpecificationRepository productSpecificationRepository,
            ProductRepository productRepository) 
    {
        this.productSpecificationRepository = productSpecificationRepository;
        this.productRepository = productRepository;
    }

    
    
    
    @Override
    @Transactional
    public ProductSpecificationResponseDto addSpecification(
            UUID productId, ProductSpecificationRequestDto request) 
    {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId
                ));

        ProductSpecification specification = new ProductSpecification();

        specification.setProduct(product);
        specification.setSpecName(request.getSpecName());
        specification.setSpecValue(request.getSpecValue());

        specification.setDisplayOrder(
                request.getDisplayOrder() != null
                        ? request.getDisplayOrder() : 0
        );

        specification.setActive(true);

        ProductSpecification savedSpecification =
                productSpecificationRepository.save(specification);

        ProductSpecificationResponseDto response =
                new ProductSpecificationResponseDto();

        response.setId(savedSpecification.getId());
        response.setProductId(product.getId());
        response.setSpecName(savedSpecification.getSpecName());
        response.setSpecValue(savedSpecification.getSpecValue());
        response.setDisplayOrder(savedSpecification.getDisplayOrder());
        response.setActive(savedSpecification.isActive());
        response.setCreatedAt(savedSpecification.getCreatedAt());
        response.setUpdatedAt(savedSpecification.getUpdatedAt());

        return response;
    }
    
    
    
    

    @Override
    @Transactional(readOnly = true)
    public List<ProductSpecificationResponseDto> getProductSpecifications(UUID productId) {

        productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId
                ));

        List<ProductSpecification> specifications =
                productSpecificationRepository
                        .findByProductIdAndActiveTrueOrderByDisplayOrderAsc(productId);

        return specifications.stream().map(specification -> {

            ProductSpecificationResponseDto response =
                    new ProductSpecificationResponseDto();

            response.setId(specification.getId());
            response.setProductId(productId);
            response.setSpecName(specification.getSpecName());
            response.setSpecValue(specification.getSpecValue());
            response.setDisplayOrder(specification.getDisplayOrder());
            response.setActive(specification.isActive());
            response.setCreatedAt(specification.getCreatedAt());
            response.setUpdatedAt(specification.getUpdatedAt());

            return response;

        }).toList();
    }
	
	
	

    @Override
    @Transactional
    public ProductSpecificationResponseDto updateSpecification(
            UUID specificationId, ProductSpecificationRequestDto request) {

        ProductSpecification specification =
                productSpecificationRepository.findById(specificationId)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Product specification not found with ID: " + specificationId
                        ));

        if (!specification.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot update inactive specification: " + specificationId
            );
        }

        specification.setSpecName(request.getSpecName());
        specification.setSpecValue(request.getSpecValue());

        specification.setDisplayOrder(
                request.getDisplayOrder() != null
                        ? request.getDisplayOrder() : 0
        );

        ProductSpecification updatedSpecification =
                productSpecificationRepository.save(specification);

        ProductSpecificationResponseDto response =
                new ProductSpecificationResponseDto();

        response.setId(updatedSpecification.getId());
        response.setProductId(updatedSpecification.getProduct().getId());
        response.setSpecName(updatedSpecification.getSpecName());
        response.setSpecValue(updatedSpecification.getSpecValue());
        response.setDisplayOrder(updatedSpecification.getDisplayOrder());
        response.setActive(updatedSpecification.isActive());
        response.setCreatedAt(updatedSpecification.getCreatedAt());
        response.setUpdatedAt(updatedSpecification.getUpdatedAt());

        return response;
    }
	
	

    @Override
    @Transactional
    public void deactivateSpecification(UUID specificationId) {

        ProductSpecification specification =
                productSpecificationRepository.findById(specificationId)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Product specification not found with ID: " + specificationId
                        ));

        if (!specification.isActive()) {
            throw new IllegalArgumentException(
                    "Product specification is already inactive: " + specificationId
            );
        }

        specification.setActive(false);

        productSpecificationRepository.save(specification);
    }

}