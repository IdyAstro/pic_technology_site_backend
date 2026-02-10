package net.pic_technology.pic_technology_site_backend.configuration.categorie;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Integer> {
    Optional<Categorie> findByTitreAndVoletIdAndDeleted(String titre, int idVolet, boolean deleted);
    List<Categorie> findByDeleted(boolean deleted, Sort sort);

    @Modifying
    @Transactional
    @Query("UPDATE Categorie c SET c.deleted=true WHERE c.id=:idCategorie")
    int deleteCategorieById(@Param("idCategorie") int idCategorie);

    @Modifying
    @Transactional
    @Query("UPDATE Services s SET s.deleted=true WHERE s.categorie.id=:idCategorie")
    int deleteServiceByCategorieId(@Param("idCategorie") int idCategorie);
}
