package net.pic_technology.pic_technology_site_backend.configuration.reseau_social;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ReseauSocialRepository extends JpaRepository<ReseauSocial, Integer> {
    List<ReseauSocial> findByDeleted(boolean deleted, Sort sort);

    @Modifying
    @Transactional
    @Query("UPDATE ReseauSocial rs SET rs.deleted=true WHERE rs.id=:idReseauSocial")
    int deleteReseauSocialById(@Param("idReseauSocial") int idReseauSocial);
}
