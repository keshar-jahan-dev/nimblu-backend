
package com.nimblu.catalog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ClassLevelRequestDto {

    @NotBlank(message = "Class name is required")
    @Size(max = 50, message = "Class name cannot exceed 50 characters")
    private String className;

    @NotNull(message = "Class number is required")
    private Integer classNumber;

    @Size(max = 300, message = "Description cannot exceed 300 characters")
    private String description;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Integer getClassNumber() {
        return classNumber;
    }

    public void setClassNumber(Integer classNumber) {
        this.classNumber = classNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
