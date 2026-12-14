
package com.nimblu.catalog.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public class ProductResponseDto {

    private UUID id;
    private String productCode;
    private String name;
    private String slug;
    private String shortDescription;
    private String description;
    private BigDecimal price;

    private UUID categoryId;
    private String categoryName;

    private Set<UUID> ageGroupIds;
    private Set<UUID> classLevelIds;
    private Set<UUID> subjectIds;

    private boolean published;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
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

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
