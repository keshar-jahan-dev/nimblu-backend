
package com.nimblu.catalog.service;

import java.util.List;
import com.nimblu.catalog.dto.request.ProductRequestDto;
import com.nimblu.catalog.dto.response.ProductResponseDto;
import com.nimblu.catalog.dto.request.ProductSearchRequestDto;
import com.nimblu.catalog.dto.response.ProductSearchResponseDto;




public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto request);

    ProductResponseDto getProductByCode(String productCode);

    ProductResponseDto getProductBySlug(String slug);

    List<ProductResponseDto> getAllProducts();

    List<ProductResponseDto> getPublicProducts();

    ProductResponseDto getPublicProductBySlug(String slug);

    ProductResponseDto updateProduct(String productCode, ProductRequestDto request);

    void publishProduct(String productCode);

    void unpublishProduct(String productCode);
    
    
    ProductSearchResponseDto searchProducts(
            ProductSearchRequestDto request,
            boolean publicOnly
    );
}
