
package com.nimblu.catalog.service;

import java.util.List;
import java.util.UUID;

import com.nimblu.catalog.dto.request.ProductImageRequestDto;
import com.nimblu.catalog.dto.response.ProductImageResponseDto;

public interface ProductImageService {

    ProductImageResponseDto addProductImage(
            UUID productId, ProductImageRequestDto request);

    List<ProductImageResponseDto> getProductImages(UUID productId);

    ProductImageResponseDto updateProductImage(
            UUID imageId, ProductImageRequestDto request);

    void deactivateProductImage(UUID imageId);
}
