package net.pic_technology.pic_technology_site_backend.configuration.volet;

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
@RequiredArgsConstructor
public class VoletService {
    
    private final VoletRepository voletRepository;

    public ResponseEntity<Object> addVolet(Volet volet){
        checkVoletTitre(volet);
        return ResponseHandler.generateResponse("Le volet "+volet.getTitre()+" a été ajouté avec succès", HttpStatus.OK, voletRepository.save(volet));
    }

    public ResponseEntity<Object> getAllVolet(){
        return ResponseHandler.generateResponse("success", HttpStatus.OK, voletRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC,"id")));
    }

    public ResponseEntity<Object> updateVolet(Volet volet){
        checkVolet(volet.getId());
        checkVoletTitre(volet);
        return ResponseHandler.generateResponse("Le volet "+volet.getTitre()+" a été modifié avec succès", HttpStatus.OK, voletRepository.save(volet));
    }

    public ResponseEntity<Object> deleteVolet(int idVolet){
        checkVolet(idVolet);
        voletRepository.deleteVoletById(idVolet);
        voletRepository.deleteCategorieByVoletId(idVolet);
        return ResponseHandler.generateResponse("Volet supprimé avec succès", HttpStatus.OK, null);
    }

    private void checkVoletTitre(Volet volet){
        Optional<Volet> optionalVolet = voletRepository.findByTitreAndDeleted(volet.getTitre(), false);
        if(optionalVolet.isPresent() && !optionalVolet.get().getTitre().equalsIgnoreCase(volet.getTitre())){
            throw new EntityExistsException("Le volet "+volet.getTitre()+" existe déjà");
        }
    }

    private void checkVolet(int idVolet){
        if (voletRepository.findById(idVolet).isEmpty()) {
            throw new EntityNotFoundException("Le volet est introuvable");
        }
    }
}
