
package com.nimblu.catalog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProductSpecificationRequestDto {

    @NotBlank(message = "Specification name is required")
    @Size(max = 100, message = "Specification name cannot exceed 100 characters")
    private String specName;

    @NotBlank(message = "Specification value is required")
    @Size(max = 500, message = "Specification value cannot exceed 500 characters")
    private String specValue;

    private Integer displayOrder;

    public String getSpecName() {
        return specName;
    }

    public void setSpecName(String specName) {
        this.specName = specName;
    }

    public String getSpecValue() {
        return specValue;
    }

    public void setSpecValue(String specValue) {
        this.specValue = specValue;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}
