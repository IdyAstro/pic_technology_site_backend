package net.pic_technology.pic_technology_site_backend.configuration.volet;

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
public interface VoletRepository extends JpaRepository<Volet, Integer> {
    Optional<Volet> findByTitreAndDeleted(String titre, boolean deleted);
    List<Volet> findByDeleted(boolean deleted, Sort sort);

    @Modifying
    @Transactional
    @Query("UPDATE Volet v SET v.deleted=true WHERE v.id=:idVolet")
    int deleteVoletById(@Param("idVolet") int idVoley);

    @Modifying
    @Transactional
    @Query("UPDATE Categorie c SET c.deleted=true WHERE c.volet.id=:idVolet")
    int deleteCategorieByVoletId(@Param("idVolet") int idVoley);
}
