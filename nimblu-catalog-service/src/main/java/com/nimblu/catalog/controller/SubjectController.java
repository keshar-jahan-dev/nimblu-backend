
package com.nimblu.catalog.controller;

import java.util.List;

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

import com.nimblu.catalog.dto.request.SubjectRequestDto;
import com.nimblu.catalog.dto.response.SubjectResponseDto;
import com.nimblu.catalog.service.SubjectService;

@RestController
@RequestMapping("/api/v1/subjects")
@Tag(
    name = "Subject Management",
    description = "APIs for managing educational subjects"
)
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    // Create Subject
    @Operation(
        summary = "Create Subject",
        description = "Creates a new educational subject"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Subject created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "409", description = "Subject already exists")
    })
    @PostMapping
    public ResponseEntity<SubjectResponseDto> createSubject(
            @Valid @RequestBody SubjectRequestDto request) {

        SubjectResponseDto response = subjectService.createSubject(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    
    
    
 // Get Public Subjects
    @Operation(
        summary = "Get Public Subjects",
        description = "Retrieves only active educational subjects for the public catalogue"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Active subjects retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<SubjectResponseDto>> getPublicSubjects() {

        List<SubjectResponseDto> response =
                subjectService.getPublicSubjects();

        return ResponseEntity.ok(response);
    }
    
    
    
    

    // Get Subject By Code
    @Operation(
        summary = "Get Subject By Code",
        description = "Retrieves a subject using its unique subject code"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Subject retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Subject not found")
    })
    @GetMapping("/{subjectCode}")
    public ResponseEntity<SubjectResponseDto> getSubjectByCode(
            @PathVariable String subjectCode) {

        SubjectResponseDto response =
                subjectService.getSubjectByCode(subjectCode);

        return ResponseEntity.ok(response);
    }

    // Update Subject
    @Operation(
        summary = "Update Subject",
        description = "Updates an existing subject using its unique subject code"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Subject updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "404", description = "Subject not found"),
        @ApiResponse(responseCode = "409", description = "Subject name already exists")
    })
    @PutMapping("/{subjectCode}")
    public ResponseEntity<SubjectResponseDto> updateSubject(
            @PathVariable String subjectCode,
            @Valid @RequestBody SubjectRequestDto request) {

        SubjectResponseDto response =
                subjectService.updateSubject(subjectCode, request);

        return ResponseEntity.ok(response);
    }

    // Deactivate Subject
    @Operation(
        summary = "Deactivate Subject",
        description = "Soft deletes a subject by setting active status to false"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Subject deactivated successfully"),
        @ApiResponse(responseCode = "404", description = "Subject not found"),
        @ApiResponse(responseCode = "400", description = "Subject is already inactive")
    })
    @DeleteMapping("/{subjectCode}")
    public ResponseEntity<Void> deactivateSubject(
            @PathVariable String subjectCode) {

        subjectService.deactivateSubject(subjectCode);

        return ResponseEntity.noContent().build();
    }
}
