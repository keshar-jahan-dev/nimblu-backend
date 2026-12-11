
package com.nimblu.auth.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import com.nimblu.auth.dto.UserResponseDto;
import com.nimblu.auth.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @SecurityRequirement(name = "Bearer Authentication")
    @GetMapping("/users")
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        Page<UserResponseDto> users = adminService.getAllUsers(pageable);

        return ResponseEntity.ok(users);
    }

    @SecurityRequirement(name = "Bearer Authentication")
    @GetMapping("/users/code/{userCode}")
    public ResponseEntity<UserResponseDto> getUserByCode(
            @PathVariable String userCode) {

        UserResponseDto user = adminService.getUserByCode(userCode);

        return ResponseEntity.ok(user);
    }

    @SecurityRequirement(name = "Bearer Authentication")
    @PatchMapping("/users/{userCode}/deactivate")
    public ResponseEntity<String> deactivateUser(
            @PathVariable String userCode) {

        adminService.deactivateUser(userCode);

        return ResponseEntity.ok("User deactivated successfully");
    }

    @SecurityRequirement(name = "Bearer Authentication")
    @PatchMapping("/users/{userCode}/activate")
    public ResponseEntity<String> activateUser(
            @PathVariable String userCode) {

        adminService.activateUser(userCode);

        return ResponseEntity.ok("User activated successfully");
    }
}
