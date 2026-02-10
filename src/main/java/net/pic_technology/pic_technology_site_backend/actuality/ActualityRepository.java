package net.pic_technology.pic_technology_site_backend.actuality;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActualityRepository extends JpaRepository<Actuality, Long> {

    Page<Actuality> findAll(Pageable pageable);
    // Recherche par titre ou contenu
    Page<Actuality> findByNomContainingIgnoreCaseOrContentContainingIgnoreCase(
            String nom, String content, Pageable pageable
    );
}
