
package com.nimblu.catalog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class AgeGroupRequestDto {

    @NotBlank(message = "Age group name is required")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    private String name;

    @NotNull(message = "Minimum age is required")
    @PositiveOrZero(message = "Minimum age cannot be negative")
    private Integer minAge;

    @NotNull(message = "Maximum age is required")
    @PositiveOrZero(message = "Maximum age cannot be negative")
    private Integer maxAge;

    @Size(max = 300, message = "Description cannot exceed 300 characters")
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getMinAge() {
        return minAge;
    }

    public void setMinAge(Integer minAge) {
        this.minAge = minAge;
    }

    public Integer getMaxAge() {
        return maxAge;
    }

    public void setMaxAge(Integer maxAge) {
        this.maxAge = maxAge;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
