package net.pic_technology.pic_technology_site_backend.configuration.categorie;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController

@RequestMapping("/api/v1")
public class CategorieController {
    
    private final CategorieService categorieService;

    public CategorieController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @PostMapping("/config/categorie/add")
    public ResponseEntity<Object> addCategorie(@Valid @RequestBody Categorie categorie) {
        return categorieService.addCategorie(categorie);
    }
    

    @GetMapping("/public/config/categorie/list")
    public ResponseEntity<Object> getAllCategorie() {
        return categorieService.getAllCategorie();
    }

    @PutMapping("/config/categorie/update")
    public ResponseEntity<Object> updateCategorie(@Valid @RequestBody Categorie categorie) {
        return categorieService.editCategorie(categorie);
    }

    @DeleteMapping("/config/categorie/delete/{id}")
    public ResponseEntity<Object> deleteCategorie(@PathVariable int id){
        return categorieService.deleteCategorie(id);
    }
    
}
