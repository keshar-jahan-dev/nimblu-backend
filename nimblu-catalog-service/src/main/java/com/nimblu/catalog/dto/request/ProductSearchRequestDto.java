package com.nimblu.catalog.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class ProductSearchRequestDto 
{

	@Size(max = 200, message = "Keyword cannot exceed 200 characters")
    private String keyword;

    private UUID categoryId;

    private UUID classLevelId;

    private UUID ageGroupId;

    private UUID subjectId;

    
    @DecimalMin(value = "0.0", message = "Minimum price cannot be negative")
    private BigDecimal minPrice;

    
    @DecimalMin(value = "0.0", message = "Maximum price cannot be negative")
    private BigDecimal maxPrice;

    
    @Min(value = 0, message = "Page must be zero or greater")
    private Integer page = 0;

    
    @Min(value = 1, message = "Page size must be at least 1")
    private Integer size = 10;

    
    @Size(max = 50, message = "Sort field name is too long")
    private String sortBy = "createdAt";

    
    @Size(max = 4, message = "Sort direction is invalid")
    private String sortDirection = "DESC";
    
    
    
    
    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
    }

    public UUID getClassLevelId() {
        return classLevelId;
    }

    public void setClassLevelId(UUID classLevelId) {
        this.classLevelId = classLevelId;
    }

    public UUID getAgeGroupId() {
        return ageGroupId;
    }

    public void setAgeGroupId(UUID ageGroupId) {
        this.ageGroupId = ageGroupId;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(UUID subjectId) {
        this.subjectId = subjectId;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }
    
    

}