package net.pic_technology.pic_technology_site_backend.equipe;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {

    // Méthode déjà fournie par JpaRepository :
    // Optional<Equipe> findById(Long id);

    // Tu peux ajouter d'autres méthodes si besoin, exemple :
    // Optional<Equipe> findByNom(String nom);

}
