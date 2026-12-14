
package com.nimblu.catalog.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.nimblu.catalog.dto.request.ProductImageRequestDto;
import com.nimblu.catalog.dto.response.ProductImageResponseDto;
import com.nimblu.catalog.service.ProductImageService;

@RestController
@Tag(
    name = "Product Image Management",
    description = "APIs for managing product images"
)
public class ProductImageController {

    private final ProductImageService productImageService;

    public ProductImageController(ProductImageService productImageService) {
        this.productImageService = productImageService;
    }

    // Add Product Image
    @Operation(
        summary = "Add Product Image",
        description = "Adds an image to an existing product"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Product image added successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid image request"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @PostMapping("/api/v1/products/{productId}/images")
    public ResponseEntity<ProductImageResponseDto> addProductImage(
            @PathVariable UUID productId,
            @Valid @RequestBody ProductImageRequestDto request) {

        ProductImageResponseDto response =
                productImageService.addProductImage(productId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get Product Images
    @Operation(
        summary = "Get Product Images",
        description = "Retrieves all active images of a product"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product images retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/api/v1/products/{productId}/images")
    public ResponseEntity<List<ProductImageResponseDto>> getProductImages(
            @PathVariable UUID productId) {

        List<ProductImageResponseDto> response =
                productImageService.getProductImages(productId);

        return ResponseEntity.ok(response);
    }

    // Update Product Image
    @Operation(
        summary = "Update Product Image",
        description = "Updates an existing product image"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product image updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid image request"),
        @ApiResponse(responseCode = "404", description = "Product image not found")
    })
    @PutMapping("/api/v1/product-images/{imageId}")
    public ResponseEntity<ProductImageResponseDto> updateProductImage(
            @PathVariable UUID imageId,
            @Valid @RequestBody ProductImageRequestDto request) {

        ProductImageResponseDto response =
                productImageService.updateProductImage(imageId, request);

        return ResponseEntity.ok(response);
    }

    // Deactivate Product Image
    @Operation(
        summary = "Deactivate Product Image",
        description = "Soft deletes an existing product image"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Product image deactivated successfully"),
        @ApiResponse(responseCode = "404", description = "Product image not found"),
        @ApiResponse(responseCode = "400", description = "Product image is already inactive")
    })
    @DeleteMapping("/api/v1/product-images/{imageId}")
    public ResponseEntity<Void> deactivateProductImage(
            @PathVariable UUID imageId) {

        productImageService.deactivateProductImage(imageId);

        return ResponseEntity.noContent().build();
    }
}
