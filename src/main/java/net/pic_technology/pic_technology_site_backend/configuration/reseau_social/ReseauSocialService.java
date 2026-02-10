package net.pic_technology.pic_technology_site_backend.configuration.reseau_social;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;

@Service
@RequiredArgsConstructor
public class ReseauSocialService {

    private final ReseauSocialRepository reseauSocialRepository;

    public ResponseEntity<Object> addReseauSocial(ReseauSocial reseauSocial) {
        checkReseauSocial(reseauSocial);
        return ResponseHandler.generateResponse("Lien réseau social ajouté avec succès", HttpStatus.OK, reseauSocialRepository.save(reseauSocial));
    }

    public ResponseEntity<Object> getAllReseauSocial() {
        return ResponseHandler.generateResponse("success", HttpStatus.OK, this.reseauSocialRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id")));
    }

    public ResponseEntity<Object> updateReseauSocial(ReseauSocial reseauSocial) {
        checkReseauSocialById(reseauSocial.getId());
        checkReseauSocial(reseauSocial);
        return ResponseHandler.generateResponse("Lien réseau social modifié avec succès", HttpStatus.OK, reseauSocialRepository.save(reseauSocial));
    }

    public ResponseEntity<Object> deleteReseauSocial(int idReseauSocial){
        checkReseauSocialById(idReseauSocial);
        reseauSocialRepository.deleteReseauSocialById(idReseauSocial);
        return ResponseHandler.generateResponse("Lien réseau social supprimé avec succès", HttpStatus.OK, null);
    }

    private void checkReseauSocial(ReseauSocial reseauSocial){
        ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll().withIgnorePaths("id").withIgnoreCase();
        if (reseauSocialRepository.exists(Example.of(reseauSocial, exampleMatcher))) {
             throw new EntityExistsException("Cet lien est déjà enregistré");
        }
    }
    
    private void checkReseauSocialById(int idReseauSocial){
        if (reseauSocialRepository.findById(idReseauSocial).isEmpty()) {
             throw new EntityNotFoundException("Réseau social introuvable");
        }
    }
    
}
