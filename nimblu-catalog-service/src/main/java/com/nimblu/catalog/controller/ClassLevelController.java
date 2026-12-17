package com.nimblu.catalog.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.nimblu.catalog.service.ClassLevelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.nimblu.catalog.dto.request.ClassLevelRequestDto;
import com.nimblu.catalog.dto.response.ClassLevelResponseDto;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;










@RestController
@RequestMapping("/api/v1/classes")
@Tag(
    name = "Class Level Management",
    description = "APIs for managing school class levels"
)
public class ClassLevelController
{

    private final ClassLevelService classLevelService;

    public ClassLevelController(ClassLevelService classLevelService) 
    {
        this.classLevelService = classLevelService;
    }
    
    
    
    @Operation(
    	    summary = "Create Class Level",
    	    description = "Creates a new school class level"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "201", description = "Class level created successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "409", description = "Class level already exists")
    	})
    	@PostMapping
    	public ResponseEntity<ClassLevelResponseDto> createClassLevel(
    	        @Valid @RequestBody ClassLevelRequestDto request) {

    	    ClassLevelResponseDto response =
    	            classLevelService.createClassLevel(request);

    	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
    	}
    
    
    
    @Operation(
    	    summary = "Get Public Class Levels",
    	    description = "Retrieves only active school class levels for the public catalogue"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(
    	        responseCode = "200",
    	        description = "Active class levels retrieved successfully"
    	    )
    	})
    	@GetMapping
    	public ResponseEntity<List<ClassLevelResponseDto>> getPublicClassLevels() {

    	    List<ClassLevelResponseDto> response =
    	            classLevelService.getPublicClassLevels();

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    
    
    @Operation(
    	    summary = "Get Class Level By Code",
    	    description = "Retrieves a school class level using its unique class code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Class level retrieved successfully"),
    	    @ApiResponse(responseCode = "404", description = "Class level not found")
    	})
    	@GetMapping("/{classCode}")
    	public ResponseEntity<ClassLevelResponseDto> getClassLevelByCode(
    	        @PathVariable String classCode) {

    	    ClassLevelResponseDto response =
    	            classLevelService.getClassLevelByCode(classCode);

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    
    
    @Operation(
    	    summary = "Update Class Level",
    	    description = "Updates an existing school class level using its unique code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Class level updated successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "404", description = "Class level not found"),
    	    @ApiResponse(responseCode = "409", description = "Class level already exists")
    	})
    	@PutMapping("/{classCode}")
    	public ResponseEntity<ClassLevelResponseDto> updateClassLevel(
    	        @PathVariable String classCode,
    	        @Valid @RequestBody ClassLevelRequestDto request) {

    	    ClassLevelResponseDto response =
    	            classLevelService.updateClassLevel(classCode, request);

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    @Operation(
    	    summary = "Deactivate Class Level",
    	    description = "Soft deletes a class level by setting active status to false"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "204", description = "Class level deactivated successfully"),
    	    @ApiResponse(responseCode = "404", description = "Class level not found"),
    	    @ApiResponse(responseCode = "400", description = "Class level is already inactive")
    	})
    	@DeleteMapping("/{classCode}")
    	public ResponseEntity<Void> deactivateClassLevel(
    	        @PathVariable String classCode) {

    	    classLevelService.deactivateClassLevel(classCode);

    	    return ResponseEntity.noContent().build();
    	}

    
    
    
    
    
    
    
    
    
    
    
}