package net.pic_technology.pic_technology_site_backend.equipe;

import jakarta.persistence.EntityNotFoundException;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class EquipeService {

    @Autowired
    private EquipeRepository equipeRepository;

    private final String uploadDir = "C:\\Users\\Diallo\\spring_boot_projects\\pic_technology_site_backend\\uploads\\Actualities";

    // ------------------- ADD -------------------
    public ResponseEntity<Object> addMemberWithPhoto(Equipe equipe, MultipartFile photo) {
        try {
            if (photo != null && !photo.isEmpty()) {
                String fileName = saveImage(photo);
                equipe.setPhoto("/uploads/Actualities/" + fileName);
            }

            equipe.setCreatedAt(LocalDateTime.now());
            Equipe saved = equipeRepository.save(equipe);

            return ResponseHandler.generateResponse(
                    "Le membre " + saved.getNom() + " a été ajouté avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de l'ajout du membre : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    // ------------------- UPDATE -------------------
    public ResponseEntity<Object> updateMemberWithPhoto(Equipe equipe, MultipartFile photo) {
        try {
            Equipe existing = equipeRepository.findById(equipe.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Membre introuvable"));

            if (photo != null && !photo.isEmpty()) {
                String fileName = saveImage(photo);
                existing.setPhoto("/uploads/Actualities/" + fileName);
            }

            existing.setNom(equipe.getNom());
            existing.setPoste(equipe.getPoste());
            existing.setDescription(equipe.getDescription());

            Equipe saved = equipeRepository.save(existing);

            return ResponseHandler.generateResponse(
                    "Le membre " + saved.getNom() + " a été modifié avec succès",
                    HttpStatus.OK,
                    saved
            );
        } catch (Exception e) {
            return ResponseHandler.generateResponse(
                    "Erreur lors de la modification du membre : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }

    // ------------------- IMAGE -------------------
    private String saveImage(MultipartFile image) throws IOException {
        String originalFilename = image.getOriginalFilename();
        String fileName = System.currentTimeMillis() + "_" + originalFilename;

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        image.transferTo(filePath.toFile());
        System.out.println("Photo sauvegardée dans : " + filePath.toAbsolutePath());

        return fileName;
    }

    // ------------------- GET-------------------
    public ResponseEntity<Object> getAllMembers() {
        return ResponseHandler.generateResponse(
                "success",
                HttpStatus.OK,
                equipeRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
        );
    }

    // ------------------- GET BY ID -------------------
    public ResponseEntity<Object> getMemberById(Long id) {
        try {
            Equipe member = equipeRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Membre introuvable avec l'id " + id));

            return ResponseHandler.generateResponse(
                    "Membre récupéré avec succès",
                    HttpStatus.OK,
                    member
            );
        } catch (EntityNotFoundException ex) {
            return ResponseHandler.generateResponse(
                    ex.getMessage(),
                    HttpStatus.NOT_FOUND,
                    null
            );
        } catch (Exception ex) {
            return ResponseHandler.generateResponse(
                    "Erreur serveur : " + ex.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }


    public ResponseEntity<Object> getRecentMembersForDashboard() {
        Pageable pageable = PageRequest.of(0, 3, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Equipe> page = equipeRepository.findAll(pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("recentMembers", page.getContent());
        response.put("totalMembers", String.format("%03d", equipeRepository.count()));

        return ResponseHandler.generateResponse("success", HttpStatus.OK, response);
    }

    public ResponseEntity<Object> deleteMember(Long id) {
        Equipe member = equipeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Membre introuvable"));

        equipeRepository.delete(member);
        return ResponseHandler.generateResponse("Membre supprimé avec succès", HttpStatus.OK, null);
    }
}
