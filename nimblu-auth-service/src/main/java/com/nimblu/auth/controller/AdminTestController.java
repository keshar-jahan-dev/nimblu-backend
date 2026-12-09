
package com.nimblu.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/admin")
public class AdminTestController {

    @SecurityRequirement(name = "Bearer Authentication")
    @GetMapping("/ping")
    public String adminPing() {
        return "Admin access granted!";
    }
}
