
package com.nimblu.catalog.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblu.catalog.entity.ProductImage;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, UUID> {

    List<ProductImage> findByProductIdOrderByDisplayOrderAsc(UUID productId);

    List<ProductImage> findByProductIdAndActiveTrueOrderByDisplayOrderAsc(UUID productId);

    Optional<ProductImage> findByProductIdAndPrimaryImageTrue(UUID productId);
}
