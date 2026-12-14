
package com.nimblu.catalog.service;

import java.util.List;
import java.util.UUID;

import com.nimblu.catalog.dto.request.ProductSpecificationRequestDto;
import com.nimblu.catalog.dto.response.ProductSpecificationResponseDto;

public interface ProductSpecificationService {

    ProductSpecificationResponseDto addSpecification(
            UUID productId, ProductSpecificationRequestDto request);

    List<ProductSpecificationResponseDto> getProductSpecifications(UUID productId);

    ProductSpecificationResponseDto updateSpecification(
            UUID specificationId, ProductSpecificationRequestDto request);

    void deactivateSpecification(UUID specificationId);
}
