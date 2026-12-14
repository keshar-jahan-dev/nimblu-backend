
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
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.nimblu.catalog.dto.request.ProductSpecificationRequestDto;
import com.nimblu.catalog.dto.response.ProductSpecificationResponseDto;
import com.nimblu.catalog.service.ProductSpecificationService;

@RestController
@Tag(
    name = "Product Specification Management",
    description = "APIs for managing product specifications"
)
public class ProductSpecificationController {

    private final ProductSpecificationService productSpecificationService;

    public ProductSpecificationController(
            ProductSpecificationService productSpecificationService) {
        this.productSpecificationService = productSpecificationService;
    }

    // Add Product Specification
    @Operation(
        summary = "Add Product Specification",
        description = "Adds a specification to an existing product"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Specification added successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid specification request"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @PostMapping("/api/v1/products/{productId}/specifications")
    public ResponseEntity<ProductSpecificationResponseDto> addSpecification(
            @PathVariable UUID productId,
            @Valid @RequestBody ProductSpecificationRequestDto request) {

        ProductSpecificationResponseDto response =
                productSpecificationService.addSpecification(productId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get Product Specifications
    @Operation(
        summary = "Get Product Specifications",
        description = "Retrieves all active specifications of a product"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Specifications retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/api/v1/products/{productId}/specifications")
    public ResponseEntity<List<ProductSpecificationResponseDto>> getProductSpecifications(
            @PathVariable UUID productId) {

        List<ProductSpecificationResponseDto> response =
                productSpecificationService.getProductSpecifications(productId);

        return ResponseEntity.ok(response);
    }

    // Update Product Specification
    @Operation(
        summary = "Update Product Specification",
        description = "Updates an existing product specification"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Specification updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid specification request"),
        @ApiResponse(responseCode = "404", description = "Specification not found")
    })
    @PutMapping("/api/v1/product-specifications/{specificationId}")
    public ResponseEntity<ProductSpecificationResponseDto> updateSpecification(
            @PathVariable UUID specificationId,
            @Valid @RequestBody ProductSpecificationRequestDto request) {

        ProductSpecificationResponseDto response =
                productSpecificationService.updateSpecification(specificationId, request);

        return ResponseEntity.ok(response);
    }

    // Deactivate Product Specification
    @Operation(
        summary = "Deactivate Product Specification",
        description = "Soft deletes an existing product specification"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Specification deactivated successfully"),
        @ApiResponse(responseCode = "400", description = "Specification is already inactive"),
        @ApiResponse(responseCode = "404", description = "Specification not found")
    })
    @DeleteMapping("/api/v1/product-specifications/{specificationId}")
    public ResponseEntity<Void> deactivateSpecification(
            @PathVariable UUID specificationId) {

        productSpecificationService.deactivateSpecification(specificationId);

        return ResponseEntity.noContent().build();
    }
}
