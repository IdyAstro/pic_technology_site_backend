package net.pic_technology.pic_technology_site_backend.Produits;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.json.JsonMapper;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProduitsService {
    @Autowired
    private ProduitsRepository produitsRepository;

    @Value("${upload.folder}")
    public String uploadFolder;

    public ResponseEntity<Object> addProduit(MultipartFile file, String produitsString) {
        Produits produits;
        try {
            produits = new JsonMapper().readValue(produitsString, Produits.class);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        checkProduitsByNom(produits);
        produits.setPhotoUrl(uploadeFile(file));
        return ResponseHandler.generateResponse("Le produit " + produits.getNom() + " à été ajouté avec succès",
                HttpStatus.OK, produitsRepository.save(produits));
    }

    public ResponseEntity<Object> getAllProduits() {
        return ResponseHandler.generateResponse("success", HttpStatus.OK,
                produitsRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id")));
    }

    public ResponseEntity<Object> getDataForDashboard(){
        Pageable pageable = PageRequest.of(0, 3, Sort.by(Sort.Direction.DESC, "id"));
        Page<Produits> pageProduits = produitsRepository.findByDeleted(false, pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("recentProduits", pageProduits.getContent());
        response.put("totalProduits", String.format("%03d", produitsRepository.countByDeleted(false)));
        return ResponseHandler.generateResponse("success", HttpStatus.OK, response);
    }

    public ResponseEntity<Object> getProduitsAccueilPage(){
        Pageable pageable = PageRequest.of(0, 8, Sort.by(Sort.Direction.DESC, "id"));
        Page<Produits> pageProduits = produitsRepository.findByDeleted(false, pageable);
        return ResponseHandler.generateResponse("success", HttpStatus.OK, pageProduits.getContent());
    }

    public ResponseEntity<Object> updateProduits(MultipartFile file, String produitsString) {
        Produits produits;
        try {
            produits = new JsonMapper().readValue(produitsString, Produits.class);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        checkProduitById(produits.getId());
        checkProduitsByNom(produits);
        Produits oldProduit = produitsRepository.findById(produits.getId()).get();
        produits.setPhotoUrl(oldProduit.getPhotoUrl());
        if (file != null) {
            if (!oldProduit.getPhotoUrl().isEmpty()) {
                deleteFile(oldProduit.getPhotoUrl());
            }
            produits.setPhotoUrl(uploadeFile(file));
        }
        return ResponseHandler.generateResponse("Le produit " + produits.getNom() + " à été modifié avec succès",
                HttpStatus.OK, produitsRepository.save(produits));
    }

    public ResponseEntity<Object> deleteProduits(int idProduit) {
        checkProduitById(idProduit);
        produitsRepository.deleteProduitById(idProduit);
        return ResponseHandler.generateResponse("Le produit à été supprimé avec succès", HttpStatus.OK, null);
    }

    public Resource getProduitImg(String imgName) {
        try {
            Path file = Paths.get(uploadFolder).resolve(imgName);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("L'image que vous demandez n'existe pas");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void checkProduitsByNom(Produits produits) {
        Optional<Produits> optionalProduit = produitsRepository.findByNomAndDeleted(produits.getNom(), false);
        if (optionalProduit.isPresent() && !optionalProduit.get().getNom().equalsIgnoreCase(produits.getNom())) {
            throw new EntityExistsException("Le produit " + produits.getNom() + " existe déjà");
        }
    }

    private void checkProduitById(int idProduit) {
        if (produitsRepository.findById(idProduit).isEmpty()) {
            throw new EntityNotFoundException("Le produit est introuvable");
        }
    }

    private String uploadeFile(MultipartFile file) {
        try {
            int index = file.getOriginalFilename().lastIndexOf(".");
            String fileName = UUID.randomUUID().toString().replaceAll("-", "")
                    + file.getOriginalFilename().substring(index);
            Path rootLocation = Paths.get(uploadFolder);
            if (Files.notExists(rootLocation)) {
                Files.createDirectories(rootLocation);
            }
            Files.copy(file.getInputStream(), rootLocation.resolve(fileName));
            return fileName;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void deleteFile(String fileName) {
        try {
            Path filePath = Paths.get(uploadFolder + "\\" + fileName);
            if (Files.exists(filePath)) {
                Files.delete(filePath);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
