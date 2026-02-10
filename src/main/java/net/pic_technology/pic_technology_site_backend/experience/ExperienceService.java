package net.pic_technology.pic_technology_site_backend.experience;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
public class ExperienceService {
    @Autowired
    private ExperienceRepository experienceRepository;

    public ResponseEntity<Object> addExperience(Experience experience) {
        checkExperienceByTitre(experience);
        return ResponseHandler.generateResponse("L'expérience "+experience.getTitre()+" à été ajoutée avec succès", HttpStatus.OK, experienceRepository.save(experience));
    }

    public ResponseEntity<Object> getAllExperience() {
        return ResponseHandler.generateResponse("success", HttpStatus.OK, experienceRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id")));
    }

    public ResponseEntity<Object> getDataForDashboard(){
        Pageable pageable = PageRequest.of(0, 3, Sort.by(Sort.Direction.DESC, "id"));
        Page<Experience> pageExperience = experienceRepository.findByDeleted(false, pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("recentExperience", pageExperience.getContent());
        response.put("totalExperience", String.format("%03d", experienceRepository.countByDeleted(false)));
        return ResponseHandler.generateResponse("success", HttpStatus.OK, response);
    }
    
    public ResponseEntity<Object> getExperienceAccueilPage(){
        Pageable pageable = PageRequest.of(0, 8, Sort.by(Sort.Direction.DESC, "id"));
        Page<Experience> pageExperience = experienceRepository.findByDeleted(false, pageable);
        return ResponseHandler.generateResponse("success", HttpStatus.OK, pageExperience.getContent());
    }

    public ResponseEntity<Object> updateExperience(Experience experience) {
        checkExperienceById(experience.getId());
        checkExperienceByTitre(experience);
        return ResponseHandler.generateResponse("L'expérience "+experience.getTitre()+" à été modifiée avec succès", HttpStatus.OK, experienceRepository.save(experience));
    }

    public ResponseEntity<Object> deleteExperience(int idExperience) {
        checkExperienceById(idExperience);
        experienceRepository.deleteExperienceById(idExperience);
        return ResponseHandler.generateResponse("L'expérience à été supprimée avec succès", HttpStatus.OK, null);
    }

    private void checkExperienceByTitre(Experience experience){
        Optional<Experience> optionalExperience = experienceRepository.findByTitreAndDeleted(experience.getTitre(), false);
        if(optionalExperience.isPresent() && !optionalExperience.get().getTitre().equalsIgnoreCase(experience.getTitre())){
            throw new EntityExistsException("L'expérience "+experience.getTitre()+" existe déjà");
        }
    }

    private void checkExperienceById(int idExperience) {
        if (experienceRepository.findById(idExperience).isEmpty()) {
            throw new EntityNotFoundException("L'experience est introuvable");          
        }
    }
    
}
