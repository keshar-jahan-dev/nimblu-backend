
package com.nimblu.catalog.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblu.catalog.entity.AgeGroup;

@Repository
public interface AgeGroupRepository extends JpaRepository<AgeGroup, UUID> 
{

    Optional<AgeGroup> findByAgeGroupCode(String ageGroupCode);

    Optional<AgeGroup> findByName(String name);

    boolean existsByAgeGroupCode(String ageGroupCode);

    boolean existsByName(String name);
    
    List<AgeGroup> findAllByActiveTrue();
}
