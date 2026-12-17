
package com.nimblu.catalog.repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nimblu.catalog.entity.ClassLevel;


@Repository
public interface ClassLevelRepository extends JpaRepository<ClassLevel, UUID> {

    Optional<ClassLevel> findByClassCode(String classCode);

    Optional<ClassLevel> findByClassName(String className);

    Optional<ClassLevel> findByClassNumber(Integer classNumber);

    boolean existsByClassCode(String classCode);

    boolean existsByClassName(String className);

    boolean existsByClassNumber(Integer classNumber);
    
    List<ClassLevel> findAllByActiveTrue();
}
