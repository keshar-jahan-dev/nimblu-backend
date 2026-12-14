
package com.nimblu.catalog.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.nimblu.catalog.dto.request.ProductRequestDto;
import com.nimblu.catalog.dto.response.ProductResponseDto;
import com.nimblu.catalog.service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
@Tag(
    name = "Product Management",
    description = "APIs for managing educational products"
)
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create Product
    @Operation(
        summary = "Create Product",
        description = "Creates a new educational product"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Product created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "404", description = "Category or mapping resource not found")
    })
    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(
            @Valid @RequestBody ProductRequestDto request) {

        ProductResponseDto response = productService.createProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Products
    @Operation(
        summary = "Get All Products",
        description = "Retrieves products from the catalog"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Products retrieved successfully")
    })
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {

        List<ProductResponseDto> response = productService.getAllProducts();

        return ResponseEntity.ok(response);
    }

    // Get Product By Code
    @Operation(
        summary = "Get Product By Code",
        description = "Retrieves a product using its unique product code"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/code/{productCode}")
    public ResponseEntity<ProductResponseDto> getProductByCode(
            @PathVariable String productCode) {

        ProductResponseDto response =
                productService.getProductByCode(productCode);

        return ResponseEntity.ok(response);
    }

    // Get Product By Slug
    @Operation(
        summary = "Get Product By Slug",
        description = "Retrieves a product using its SEO-friendly slug"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/{slug}")
    public ResponseEntity<ProductResponseDto> getProductBySlug(
            @PathVariable String slug) {

        ProductResponseDto response = productService.getProductBySlug(slug);

        return ResponseEntity.ok(response);
    }

    // Update Product
    @Operation(
        summary = "Update Product",
        description = "Updates an existing product using its product code"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "404", description = "Product or related resource not found")
    })
    @PutMapping("/{productCode}")
    public ResponseEntity<ProductResponseDto> updateProduct(
            @PathVariable String productCode,
            @Valid @RequestBody ProductRequestDto request) {

        ProductResponseDto response =
                productService.updateProduct(productCode, request);

        return ResponseEntity.ok(response);
    }

    // Publish Product
    @Operation(
        summary = "Publish Product",
        description = "Makes a product published in the catalog"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Product published successfully"),
        @ApiResponse(responseCode = "400", description = "Product is already published"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @PutMapping("/{productCode}/publish")
    public ResponseEntity<Void> publishProduct(
            @PathVariable String productCode) {

        productService.publishProduct(productCode);

        return ResponseEntity.noContent().build();
    }

    // Unpublish Product
    @Operation(
        summary = "Unpublish Product",
        description = "Removes a product from the published catalog"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Product unpublished successfully"),
        @ApiResponse(responseCode = "400", description = "Product is already unpublished"),
        @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @PutMapping("/{productCode}/unpublish")
    public ResponseEntity<Void> unpublishProduct(
            @PathVariable String productCode) 
    {

        productService.unpublishProduct(productCode);

        return ResponseEntity.noContent().build();
    }
}
