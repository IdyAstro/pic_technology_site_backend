package net.pic_technology.pic_technology_site_backend.services;

import java.util.List;
import java.util.Map;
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
public interface ServicesRepository extends JpaRepository<Services, Integer> {
    Optional<Services> findByNomAndCategorieIdAndDeleted(String titre, int idCategorie, boolean deleted);
    List<Services> findByDeleted(boolean deleted, Sort sort);
    List<Services> findByCategorieVoletIdAndDeleted(int idVolet, boolean deleted);
    List<Services> findByCategorieVoletIdAndCategorieIdAndDeleted(int idVolet, int idCategorie, boolean deleted);
    Page<Services> findByDeleted(boolean deleted, Pageable pageable);
    List<Services> findByCategorieIdAndDeletedFalse(int categorieId);
    List<Services> findByDeleted(boolean deleted);



    @Transactional
    @Modifying
    @Query("UPDATE Services s SET s.deleted=true WHERE s.id=:idServices")
    int deleteServicesById(@Param("idServices") int idServices);

    @Query(value = "SELECT v.titre, ((SELECT COUNT(s.id) FROM services s, categorie c WHERE c.volet_id = v.id AND s.categorie_id = c.id AND c.deleted=0 AND s.deleted=0) * 100.0) / COUNT(s1.id) as percent FROM services s1, volet v WHERE v.deleted=0 GROUP BY v.id;", nativeQuery = true)
    List<Map<String,Object>> getPercentServiceByVolet();

    int countByDeleted(boolean deleted);

    @Query(value = "SELECT s.* FROM services s JOIN categorie c ON s.categorie_id = c.id AND c.deleted = 0 AND ( SELECT COUNT(*) FROM services s2 WHERE s2.categorie_id = s.categorie_id AND s2.id >= s.id ) <= 2 ORDER BY c.id, s.id DESC LIMIT 8;", nativeQuery = true)
    List<Services> getServiceAccueilPage();

    @Query("""
SELECT DISTINCT s FROM Services s
JOIN FETCH s.categorie c
JOIN FETCH c.volet
WHERE s.deleted = false
""")
    List<Services> findAllForMenu();
    @Query("""
        SELECT s FROM Services s
        WHERE s.deleted = false
        AND s.categorie.deleted = false
        AND s.categorie.volet.id = :voletId
    """)
    List<Services> findAllByVoletId(@Param("voletId") int voletId);
}
