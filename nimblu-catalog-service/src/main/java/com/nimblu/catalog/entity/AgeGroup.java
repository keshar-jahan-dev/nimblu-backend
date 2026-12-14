
package com.nimblu.catalog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "age_groups")
public class AgeGroup extends BaseEntity {

    @Column(name = "age_group_code", nullable = false, unique = true, length = 20)
    private String ageGroupCode;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "min_age", nullable = false)
    private Integer minAge;

    @Column(name = "max_age", nullable = false)
    private Integer maxAge;

    @Column(length = 300)
    private String description;

    @Column(nullable = false)
    private boolean active = true;

    public String getAgeGroupCode() {
        return ageGroupCode;
    }

    public void setAgeGroupCode(String ageGroupCode) {
        this.ageGroupCode = ageGroupCode;
    }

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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
