package net.pic_technology.pic_technology_site_backend.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


import net.pic_technology.pic_technology_site_backend.dto.CategorieMenuDTO;
import net.pic_technology.pic_technology_site_backend.dto.ServiceMenuDTO;
import net.pic_technology.pic_technology_site_backend.dto.VoletMenuDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityExistsException;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.*;
import java.io.IOException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;
@Service
@RequiredArgsConstructor
@Slf4j
public class ServicesService {

    @Autowired
    private ServicesRepository servicesRepository;

    // 🔴 Chemin ABSOLU (comme Actuality)
    private final String uploadDir =
            "C:\\Users\\Diallo\\spring_boot_projects\\pic_technology_site_backend\\uploads\\Services";

    /* ===================== AJOUT ===================== */
    public ResponseEntity<Object> addServices(Services services, MultipartFile image) {
        try {
            checkServiceByNomeAndCategorieId(services);

            if (image != null && !image.isEmpty()) {
                saveImage(image, services);
            }

            Services saved = servicesRepository.save(services);

            return ResponseHandler.generateResponse(
                    "Le service " + saved.getNom() + " a été ajouté avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de l'ajout du service : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    /* ===================== MODIFICATION ===================== */
    public ResponseEntity<Object> updateServices(Services services, MultipartFile image) {
        try {
            Services existingService = servicesRepository.findById(services.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Le service est introuvable"));

            checkServiceByNomeAndCategorieId(services);

            if (image != null && !image.isEmpty()) {
                saveImage(image, existingService);
            }

            existingService.setNom(services.getNom());
            existingService.setCategorie(services.getCategorie());
            existingService.setDeleted(services.isDeleted());

            Services saved = servicesRepository.save(existingService);

            return ResponseHandler.generateResponse(
                    "Le service " + saved.getNom() + " a été modifié avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de la modification du service : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    /* ===================== SAUVEGARDE IMAGE (LOGIQUE IDENTIQUE À ACTUALITY) ===================== */
    private void saveImage(MultipartFile image, Services services) throws IOException {
        String originalFilename = image.getOriginalFilename();
        String fileName = System.currentTimeMillis() + "_" + originalFilename;

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        image.transferTo(filePath.toFile());

        // URL stockée en base
        services.setPhotoUrl("/uploads/Services/" + fileName);

        log.info("Image service sauvegardée : {}", filePath.toAbsolutePath());
    }
    /* ===================== SAUVEGARDE IMAGE ===================== */
    private String saveImage(MultipartFile image) {
        try {
            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(fileName);
            Files.copy(image.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // chemin stocké en base
            return "services/" + fileName;

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'enregistrement de l'image", e);
        }
    }

    /* ===================== AUTRES MÉTHODES ===================== */

    public ResponseEntity<Object> getAllServices() {
        return ResponseHandler.generateResponse(
                "success",
                HttpStatus.OK,
                servicesRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id"))
        );
    }

    public ResponseEntity<Object> deleteServices(int idServices) {
        checkServicesById(idServices);
        servicesRepository.deleteServicesById(idServices);
        return ResponseHandler.generateResponse("Service supprimé avec succès", HttpStatus.OK, null);
    }

    private void checkServiceByNomeAndCategorieId(Services services) {
        Optional<Services> optionalService =
                servicesRepository.findByNomAndCategorieIdAndDeleted(
                        services.getNom(),
                        services.getCategorie().getId(),
                        false
                );

        if (optionalService.isPresent() && optionalService.get().getId() != services.getId()) {
            throw new EntityExistsException(
                    "Le service " + services.getNom() +
                            " existe déjà dans la catégorie " +
                            services.getCategorie().getTitre()
            );
        }
    }


    public ResponseEntity<Object> getDataForDashboard(){
        Pageable pageable = PageRequest.of(0, 3, Sort.by(Sort.Direction.DESC, "id"));
        Page<Services> pageService = servicesRepository.findByDeleted(false, pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("recentService", pageService.getContent());
        response.put("stat", servicesRepository.getPercentServiceByVolet());
        response.put("totalService", String.format("%03d", servicesRepository.countByDeleted(false)));
        return ResponseHandler.generateResponse("success", HttpStatus.OK, response);
    }

    public ResponseEntity<Object> getServiceSiteAccueilPage(){
        return ResponseHandler.generateResponse("success", HttpStatus.OK, servicesRepository.getServiceAccueilPage());
    }


    public ResponseEntity<Object> getServiceMenu() {

        List<Services> services = servicesRepository.findByDeleted(false);

        Map<Integer, VoletMenuDTO> voletMap = new HashMap<>();

        for (Services s : services) {

            var categorie = s.getCategorie();
            var volet = categorie.getVolet();

            voletMap.putIfAbsent(
                    volet.getId(),
                    new VoletMenuDTO(volet.getId(), volet.getTitre(), new ArrayList<>())
            );

            VoletMenuDTO voletDTO = voletMap.get(volet.getId());

            CategorieMenuDTO categorieDTO = voletDTO.getCategories()
                    .stream()
                    .filter(c -> c.getId() == categorie.getId())
                    .findFirst()
                    .orElseGet(() -> {
                        CategorieMenuDTO newCat =
                                new CategorieMenuDTO(categorie.getId(), categorie.getTitre(), new ArrayList<>());
                        voletDTO.getCategories().add(newCat);
                        return newCat;
                    });

            categorieDTO.getServices()
                    .add(new ServiceMenuDTO(s.getId(), s.getNom()));
        }

        return ResponseEntity.ok(voletMap.values());
    }


    public ResponseEntity<Object> getServiceByIdVoletAndIdCategorie(int idVolet, int idCategorie) {
        List<Services> listServices = new ArrayList<>();

        if (idVolet == 0 && idCategorie == 0) {
            listServices = servicesRepository.findByDeleted(false, Sort.by(Sort.Direction.DESC, "id"));
        } else {
            if (idVolet != 0 && idCategorie == 0) {
                listServices = servicesRepository.findByCategorieVoletIdAndDeleted(idVolet, false);
            } else {
                listServices = servicesRepository
                        .findByCategorieVoletIdAndCategorieIdAndDeleted(idVolet, idCategorie, false);
            }
        }

        return ResponseHandler.generateResponse("success", HttpStatus.OK, listServices);
    }


    public ResponseEntity<Object> getServicesVolet1() {
        List<Services> servicesVolet1 =
                servicesRepository.findByCategorieVoletIdAndDeleted(1, false);

        return ResponseHandler.generateResponse(
                "Services du volet 1 récupérés avec succès",
                HttpStatus.OK,
                servicesVolet1
        );
    }


    private void checkServicesById(int idServices) {
        if (servicesRepository.findById(idServices).isEmpty()) {
            throw new EntityNotFoundException("Le service est introuvable");
        }
    }
}

