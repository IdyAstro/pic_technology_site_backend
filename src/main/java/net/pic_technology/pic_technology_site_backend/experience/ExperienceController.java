package net.pic_technology.pic_technology_site_backend.experience;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ExperienceController {
    @Autowired
    private  ExperienceService experienceService;



    @PostMapping("/experience/add")
    public ResponseEntity<Object> addExperience(@Valid @RequestBody Experience experience) {
        return experienceService.addExperience(experience);
    }

    @GetMapping("/public/experience/list")
    public ResponseEntity<Object> getAllExperience(){
        return experienceService.getAllExperience();
    }

    @GetMapping("/public/experience/accueil")
    public ResponseEntity<Object> getExperienceAccueilPage(){
        return experienceService.getExperienceAccueilPage();
    }

    @GetMapping("/experience/dasboard")
    public ResponseEntity<Object> getDataForDashboard() {
        return experienceService.getDataForDashboard();
    }

    @PutMapping("/experience/update")
    public ResponseEntity<Object> updateExperience(@Valid @RequestBody Experience experience){
        return experienceService.updateExperience(experience);
    }

    @DeleteMapping("/experience/delete/{id}")
    public ResponseEntity<Object> deleteExperience(@PathVariable int id) {
        return experienceService.deleteExperience(id);
    }

}
