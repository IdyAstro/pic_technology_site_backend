package net.pic_technology.pic_technology_site_backend.configuration.reseau_social;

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
public class ReseauSocialController {
    
    private final ReseauSocialService reseauSocialService;

    @PostMapping("/config/rs/add")
    public ResponseEntity<Object> addReseauSocial(@Valid @RequestBody ReseauSocial reseauSocial){
        return reseauSocialService.addReseauSocial(reseauSocial);
    }

    @GetMapping("/public/config/rs/list")
    public ResponseEntity<Object> getAllReseauSocial() {
        return reseauSocialService.getAllReseauSocial();
    }

    @PutMapping("/config/rs/update/")
    public ResponseEntity<Object> updateReseauSocial(@Valid @RequestBody ReseauSocial reseauSocial) {
        return reseauSocialService.updateReseauSocial(reseauSocial);
    }

    @DeleteMapping("/config/rs/delete/{id}")
    public ResponseEntity<Object> deleteReseauSocial(@PathVariable int id) {
        return reseauSocialService.deleteReseauSocial(id);
    }

}
