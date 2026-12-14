
package com.nimblu.catalog.service;

import java.util.List;

import com.nimblu.catalog.dto.request.ProductRequestDto;
import com.nimblu.catalog.dto.response.ProductResponseDto;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto request);

    ProductResponseDto getProductByCode(String productCode);

    ProductResponseDto getProductBySlug(String slug);

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto updateProduct(String productCode, ProductRequestDto request);

    void publishProduct(String productCode);

    void unpublishProduct(String productCode);
}
