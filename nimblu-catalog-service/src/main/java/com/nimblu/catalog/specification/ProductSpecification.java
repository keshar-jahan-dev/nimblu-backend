
package com.nimblu.catalog.specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.nimblu.catalog.entity.Product;

import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public final class ProductSpecification
{

    private ProductSpecification() {
    }

    public static Specification<Product> build(
            String keyword,
            UUID categoryId,
            UUID classLevelId,
            UUID ageGroupId,
            UUID subjectId,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            boolean publicOnly) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (keyword != null && !keyword.isBlank()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + keyword.trim().toLowerCase() + "%"
                    )
                );
            }

            if (categoryId != null) {
                predicates.add(
                    criteriaBuilder.equal(
                        root.get("category").get("id"),
                        categoryId
                    )
                );
            }

            if (classLevelId != null) {
                var classLevelJoin = root.join(
                    "classLevels", JoinType.INNER
                );

                predicates.add(
                    criteriaBuilder.equal(
                        classLevelJoin.get("id"), classLevelId
                    )
                );

                if (publicOnly) {
                    predicates.add(
                        criteriaBuilder.isTrue(
                            classLevelJoin.get("active")
                        )
                    );
                }
            }

            if (ageGroupId != null) {
                var ageGroupJoin = root.join(
                    "ageGroups", JoinType.INNER
                );

                predicates.add(
                    criteriaBuilder.equal(
                        ageGroupJoin.get("id"), ageGroupId
                    )
                );

                if (publicOnly) {
                    predicates.add(
                        criteriaBuilder.isTrue(
                            ageGroupJoin.get("active")
                        )
                    );
                }
            }

            if (subjectId != null) {
                var subjectJoin = root.join(
                    "subjects", JoinType.INNER
                );

                predicates.add(
                    criteriaBuilder.equal(
                        subjectJoin.get("id"), subjectId
                    )
                );

                if (publicOnly) {
                    predicates.add(
                        criteriaBuilder.isTrue(
                            subjectJoin.get("active")
                        )
                    );
                }
            }

            if (minPrice != null) {
                predicates.add(
                    criteriaBuilder.greaterThanOrEqualTo(
                        root.get("price"), minPrice
                    )
                );
            }

            if (maxPrice != null) {
                predicates.add(
                    criteriaBuilder.lessThanOrEqualTo(
                        root.get("price"), maxPrice
                    )
                );
            }

            if (publicOnly) {
                predicates.add(
                    criteriaBuilder.isTrue(root.get("published"))
                );

                predicates.add(
                    criteriaBuilder.isTrue(
                        root.get("category").get("active")
                    )
                );
            }

            if (query != null) {
                query.distinct(true);
            }

            return criteriaBuilder.and(
                predicates.toArray(new Predicate[0])
            );
        };
    }
}
