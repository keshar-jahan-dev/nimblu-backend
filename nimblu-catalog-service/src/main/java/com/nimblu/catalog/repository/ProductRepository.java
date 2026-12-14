
package com.nimblu.catalog.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblu.catalog.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findByProductCode(String productCode);

    Optional<Product> findBySlug(String slug);

    boolean existsByProductCode(String productCode);

    boolean existsBySlug(String slug);
}
