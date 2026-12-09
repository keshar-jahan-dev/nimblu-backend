
package com.nimblu.auth.dto;

import java.util.List;
import java.util.UUID;

public class UserResponseDto {

    private UUID id;
    private String userCode;
    private String name;
    private String email;
    private List<String> roles;
    private boolean active;

    public UserResponseDto(
            UUID id,
            String userCode,
            String name,
            String email,
            List<String> roles,
            boolean active) {

        this.id = id;
        this.userCode = userCode;
        this.name = name;
        this.email = email;
        this.roles = roles;
        this.active = active;
    }

    public UUID getId() {
        return id;
    }

    public String getUserCode() {
        return userCode;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public boolean isActive() {
        return active;
    }
}
