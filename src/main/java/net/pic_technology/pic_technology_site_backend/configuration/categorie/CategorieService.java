package net.pic_technology.pic_technology_site_backend.configuration.categorie;

import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;

@Service

public class CategorieService {
    
    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public ResponseEntity<Object> addCategorie(Categorie categorie){
        checkCategorieByTitreAndVoletId(categorie);
        return ResponseHandler.generateResponse("La catégorie "+categorie.getTitre()+" à été ajoutée avec succès", HttpStatus.OK, categorieRepository.save(categorie));
    }

    public ResponseEntity<Object> editCategorie(Categorie categorie){
        checkCategorie(categorie.getId());
        checkCategorieByTitreAndVoletId(categorie);
        return ResponseHandler.generateResponse("La catégorie "+categorie.getTitre()+" à été modifiée avec succès", HttpStatus.OK, categorieRepository.save(categorie));
    }

    public ResponseEntity<Object> getAllCategorie(){
        return ResponseHandler.generateResponse("success", HttpStatus.OK, categorieRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id")));
    }

    public ResponseEntity<Object> deleteCategorie(int idCategorie){
        checkCategorie(idCategorie);
        categorieRepository.deleteCategorieById(idCategorie);
        categorieRepository.deleteServiceByCategorieId(idCategorie);
        return ResponseHandler.generateResponse("Catégorie supprimée avec succès", HttpStatus.OK, null);
    }

    private void checkCategorie(int idCategorie){
        if (categorieRepository.findById(idCategorie).isEmpty()) {
            throw new EntityNotFoundException("La catégorie est introuvable");
        }
    }

    private void checkCategorieByTitreAndVoletId(Categorie categorie) {
        Optional<Categorie> optionalCategorie = categorieRepository.findByTitreAndVoletIdAndDeleted(categorie.getTitre(), categorie.getVolet().getId(), false);
        if (optionalCategorie.isPresent() && !optionalCategorie.get().getTitre().equalsIgnoreCase(categorie.getTitre())) {
            throw new EntityExistsException("La catégorie "+categorie.getTitre()+" existe déjà dans le volet "+categorie.getVolet().getTitre());
        }
    }
}
