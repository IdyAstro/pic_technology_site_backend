package net.pic_technology.pic_technology_site_backend.Produits;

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
public interface ProduitsRepository extends JpaRepository<Produits, Integer> {
    
    Optional<Produits> findByNomAndDeleted(String nom, boolean deleted);
    List<Produits> findByDeleted(boolean deleted, Sort sort);
    Page<Produits> findByDeleted(boolean deleted, Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Produits p SET p.deleted = true WHERE p.id = :idProduits")
    int deleteProduitById(@Param("idProduits") int idProduits);

    int countByDeleted(boolean deleted);
}
