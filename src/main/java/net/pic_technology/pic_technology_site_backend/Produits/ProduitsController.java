package net.pic_technology.pic_technology_site_backend.Produits;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ProduitsController {
    @Autowired
    private ProduitsService produitsService;

    @PostMapping("/produits/add")
    public ResponseEntity<Object> addProduit(@RequestParam("file") MultipartFile file,
            @RequestParam("produit") String produitString) {
        return produitsService.addProduit(file, produitString);
    }

    @GetMapping("/public/produits/list")
    public ResponseEntity<Object> getAllProduits() {
        return produitsService.getAllProduits();
    }

    @GetMapping("/produits/dasboard")
    public ResponseEntity<Object> getDataForDashboard() {
        return produitsService.getDataForDashboard();
    }

    @GetMapping("/public/produits/accueil")
    public ResponseEntity<Object> getProduitsAccueilPage() {
        return produitsService.getProduitsAccueilPage();
    }

    @GetMapping("/public/produits/img/{imagename:.+}")
    public ResponseEntity<Resource> getFile(@PathVariable String imagename) {
        Resource file = produitsService.getProduitImg(imagename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }

    @PutMapping("/produits/update")
    public ResponseEntity<Object> updateProduit(@RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam("produit") String produitString) {
        return produitsService.updateProduits(file, produitString);
    }

    @DeleteMapping("/produits/delete/{id}")
    public ResponseEntity<Object> deleteProduit(@PathVariable int id) {
        return produitsService.deleteProduits(id);
    }
}
