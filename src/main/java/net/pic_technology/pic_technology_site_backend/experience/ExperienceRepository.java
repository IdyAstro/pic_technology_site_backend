package net.pic_technology.pic_technology_site_backend.experience;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Integer> {
    Optional<Experience> findByTitreAndDeleted(String titre, boolean deleted);
    List<Experience> findByDeleted(boolean deleted, Sort sort);
    Page<Experience> findByDeleted(boolean deleted, Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Experience e SET e.deleted=true WHERE e.id=:idExperience")
    int deleteExperienceById(@Param("idExperience") int idExperience);

    int countByDeleted(boolean deleted);
}
