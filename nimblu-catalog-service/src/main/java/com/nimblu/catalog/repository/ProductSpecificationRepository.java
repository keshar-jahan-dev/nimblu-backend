
package com.nimblu.catalog.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblu.catalog.entity.ProductSpecification;

@Repository
public interface ProductSpecificationRepository
        extends JpaRepository<ProductSpecification, UUID> {

    List<ProductSpecification> findByProductIdOrderByDisplayOrderAsc(UUID productId);

    List<ProductSpecification> findByProductIdAndActiveTrueOrderByDisplayOrderAsc(UUID productId);
}
