
package com.nimblu.catalog.repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nimblu.catalog.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> 
{

    Optional<Category> findByCategoryCode(String categoryCode);

    Optional<Category> findByName(String name);

    boolean existsByCategoryCode(String categoryCode);

    boolean existsByName(String name);
    
    
    List<Category> findAllByActiveTrue();
}
