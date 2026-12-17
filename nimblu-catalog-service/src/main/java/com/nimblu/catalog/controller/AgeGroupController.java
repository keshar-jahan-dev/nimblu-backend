package com.nimblu.catalog.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.nimblu.catalog.service.AgeGroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.nimblu.catalog.dto.request.AgeGroupRequestDto;
import com.nimblu.catalog.dto.response.AgeGroupResponseDto;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
@RequestMapping("/api/v1/age-groups")
@Tag(
    name = "Age Group Management",
    description = "APIs for managing product age groups"
)
public class AgeGroupController 
{

    private final AgeGroupService ageGroupService;

    public AgeGroupController(AgeGroupService ageGroupService) 
    {
        this.ageGroupService = ageGroupService;
    }
    
    
    
    
    @Operation(
    	    summary = "Create Age Group",
    	    description = "Creates a new product age group"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "201", description = "Age group created successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "409", description = "Age group already exists")
    	})
    	@PostMapping
    	public ResponseEntity<AgeGroupResponseDto> createAgeGroup(
    	        @Valid @RequestBody AgeGroupRequestDto request) {

    	    AgeGroupResponseDto response = ageGroupService.createAgeGroup(request);

    	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
    	}
    
    
    
    
    @Operation(
    	    summary = "Get Public Age Groups",
    	    description = "Retrieves only active age groups for the public catalogue"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(
    	        responseCode = "200",
    	        description = "Active age groups retrieved successfully"
    	    )
    	})
    	@GetMapping
    	public ResponseEntity<List<AgeGroupResponseDto>> getPublicAgeGroups() {

    	    List<AgeGroupResponseDto> response =
    	            ageGroupService.getPublicAgeGroups();

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    
    
    @Operation(
    	    summary = "Get Age Group By Code",
    	    description = "Retrieves an age group using its unique age group code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Age group retrieved successfully"),
    	    @ApiResponse(responseCode = "404", description = "Age group not found")
    	})
    	@GetMapping("/{ageGroupCode}")
    	public ResponseEntity<AgeGroupResponseDto> getAgeGroupByCode(
    	        @PathVariable String ageGroupCode) {

    	    AgeGroupResponseDto response =
    	            ageGroupService.getAgeGroupByCode(ageGroupCode);

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    
    
    @Operation(
    	    summary = "Update Age Group",
    	    description = "Updates an existing age group using its unique code"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "200", description = "Age group updated successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid request data"),
    	    @ApiResponse(responseCode = "404", description = "Age group not found"),
    	    @ApiResponse(responseCode = "409", description = "Age group name already exists")
    	})
    	@PutMapping("/{ageGroupCode}")
    	public ResponseEntity<AgeGroupResponseDto> updateAgeGroup(
    	        @PathVariable String ageGroupCode,
    	        @Valid @RequestBody AgeGroupRequestDto request) {

    	    AgeGroupResponseDto response =
    	            ageGroupService.updateAgeGroup(ageGroupCode, request);

    	    return ResponseEntity.ok(response);
    	}
    
    
    
    
    @Operation(
    	    summary = "Deactivate Age Group",
    	    description = "Soft deletes an age group by setting active status to false"
    	)
    	@ApiResponses(value = {
    	    @ApiResponse(responseCode = "204", description = "Age group deactivated successfully"),
    	    @ApiResponse(responseCode = "404", description = "Age group not found"),
    	    @ApiResponse(responseCode = "400", description = "Age group is already inactive")
    	})
    	@DeleteMapping("/{ageGroupCode}")
    	public ResponseEntity<Void> deactivateAgeGroup(
    	        @PathVariable String ageGroupCode) {

    	    ageGroupService.deactivateAgeGroup(ageGroupCode);

    	    return ResponseEntity.noContent().build();
    	}

}





