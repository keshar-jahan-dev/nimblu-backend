
package com.nimblu.catalog.dto.request;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductRequestDto {

    @NotBlank(message = "Product name is required")
    @Size(max = 200, message = "Product name cannot exceed 200 characters")
    private String name;

    @Size(max = 500, message = "Short description cannot exceed 500 characters")
    private String shortDescription;

    private String description;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Category ID is required")
    private UUID categoryId;

    private Set<UUID> ageGroupIds;

    private Set<UUID> classLevelIds;

    private Set<UUID> subjectIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
    }

    public Set<UUID> getAgeGroupIds() {
        return ageGroupIds;
    }

    public void setAgeGroupIds(Set<UUID> ageGroupIds) {
        this.ageGroupIds = ageGroupIds;
    }

    public Set<UUID> getClassLevelIds() {
        return classLevelIds;
    }

    public void setClassLevelIds(Set<UUID> classLevelIds) {
        this.classLevelIds = classLevelIds;
    }

    public Set<UUID> getSubjectIds() {
        return subjectIds;
    }

    public void setSubjectIds(Set<UUID> subjectIds) {
        this.subjectIds = subjectIds;
    }
}
