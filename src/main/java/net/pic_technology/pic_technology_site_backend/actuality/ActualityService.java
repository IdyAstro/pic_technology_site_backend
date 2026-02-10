package net.pic_technology.pic_technology_site_backend.actuality;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.facebook.FacebookService;
import net.pic_technology.pic_technology_site_backend.twitter.TwitterService;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ActualityService {

    @Autowired
    private ActualityRepository actualityRepository;

    @Autowired
    private FacebookService facebookService;

    @Autowired
    private TwitterService twitterService;


    // Chemin absolu pour stocker les images (Windows)
    private final String uploadDir = "C:\\Users\\Diallo\\spring_boot_projects\\pic_technology_site_backend\\uploads\\Actualities";

    // ------------------- ADD -------------------
    public ResponseEntity<Object> addActualityWithImage(Actuality actuality, MultipartFile image) {
        try {
            if (image != null && !image.isEmpty()) {
                saveImage(image, actuality);
            }

            actuality.setPublishedAt(LocalDateTime.now());
            Actuality saved = actualityRepository.save(actuality);

            // PUBLICATION FACEBOOK AUTOMATIQUE
            facebookService.publishActuality(saved);
            twitterService.publishActuality(saved);

            return ResponseHandler.generateResponse(
                    "L'actualité " + saved.getNom() + " a été ajoutée avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de l'ajout de l'actualité : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    // ------------------- UPDATE -------------------
    public ResponseEntity<Object> updateActualityWithImage(Actuality actuality, MultipartFile image) {
        try {
            Actuality existing = actualityRepository.findById(actuality.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Actualité introuvable"));

            if (image != null && !image.isEmpty()) {
                saveImage(image, existing);
            }

            existing.setNom(actuality.getNom());
            existing.setContent(actuality.getContent());
            existing.setUpdatedAt(LocalDateTime.now());

            Actuality saved = actualityRepository.save(existing);

            return ResponseHandler.generateResponse(
                    "L'actualité " + saved.getNom() + " a été modifiée avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de la modification de l'actualité : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }


    private void saveImage(MultipartFile image, Actuality actuality) throws IOException {
        String originalFilename = image.getOriginalFilename();
        String fileName = System.currentTimeMillis() + "_" + originalFilename;

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        Path filePath = uploadPath.resolve(fileName);
        image.transferTo(filePath.toFile());


        actuality.setImageUrl("/uploads/Actualities/" + fileName);

        System.out.println("Image sauvegardée : " + filePath.toAbsolutePath());
    }


    public ResponseEntity<Object> getAllActualities(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publishedAt"));

        Page<Actuality> pagedResult = actualityRepository.findAll(pageable);

        return ResponseHandler.generateResponse(
                "success",
                HttpStatus.OK,
                pagedResult
        );
    }

    public ResponseEntity<Object> searchActualities(String keyword, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publishedAt"));
        Page<Actuality> pagedResult = actualityRepository
                .findByNomContainingIgnoreCaseOrContentContainingIgnoreCase(keyword, keyword, pageable);

        return ResponseHandler.generateResponse("success", HttpStatus.OK, pagedResult);
    }



    // ------------------- GET RECENT -------------------
    public ResponseEntity<Object> getRecentActualitiesForDashboard() {
        Pageable pageable = PageRequest.of(0, 3, Sort.by(Sort.Direction.DESC, "publishedAt"));
        Page<Actuality> page = actualityRepository.findAll(pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("recentActualities", page.getContent());
        response.put("totalActualities", String.format("%03d", actualityRepository.count()));

        return ResponseHandler.generateResponse("success", HttpStatus.OK, response);
    }

    // ------------------- GET BY ID -------------------
    public ResponseEntity<Object> getActualityById(Long id) {
        try {
            Actuality actuality = actualityRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Actualité introuvable"));

            return ResponseHandler.generateResponse(
                    "Actualité trouvée avec succès",
                    HttpStatus.OK,
                    actuality
            );
        } catch (EntityNotFoundException e) {
            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND,
                    null
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de la récupération de l'actualité : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    // ------------------- DELETE -------------------
    public ResponseEntity<Object> deleteActuality(Long id) {
        Actuality actuality = actualityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Actualité introuvable"));

        actualityRepository.delete(actuality);
        return ResponseHandler.generateResponse("Actualité supprimée avec succès", HttpStatus.OK, null);
    }
}
