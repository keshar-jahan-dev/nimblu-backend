
package com.nimblu.catalog.repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nimblu.catalog.entity.Subject;


@Repository
public interface SubjectRepository extends JpaRepository<Subject, UUID> {

    Optional<Subject> findBySubjectCode(String subjectCode);

    Optional<Subject> findByName(String name);

    boolean existsBySubjectCode(String subjectCode);

    boolean existsByName(String name);
    List<Subject> findAllByActiveTrue();
}
