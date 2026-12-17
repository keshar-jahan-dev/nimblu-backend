
package com.nimblu.catalog.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nimblu.catalog.entity.Product;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;




@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>, JpaSpecificationExecutor<Product> 
{

    Optional<Product> findByProductCode(String productCode);

    Optional<Product> findBySlug(String slug);

    boolean existsByProductCode(String productCode);

    boolean existsBySlug(String slug);

    // Public catalogue: published products with active category
    List<Product> findAllByPublishedTrueAndCategory_ActiveTrue();

    // Public product details: published product with active category
    Optional<Product> findBySlugAndPublishedTrueAndCategory_ActiveTrue(String slug);
}
