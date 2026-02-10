package net.pic_technology.pic_technology_site_backend.equipe;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/equipe")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class EquipeController {

    @Autowired
    private EquipeService equipeService;

    // ------------------- ADD -------------------
    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<Object> addMember(
            @RequestPart("equipe") @Valid Equipe equipe,
            @RequestPart(value = "photo", required = false) MultipartFile photo) {

        return equipeService.addMemberWithPhoto(equipe, photo);
    }

    // ------------------- UPDATE -------------------
    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<Object> updateMember(
            @PathVariable Long id,
            @RequestPart("equipe") @Valid Equipe equipe,
            @RequestPart(value = "photo", required = false) MultipartFile photo) {

        equipe.setId(id);
        return equipeService.updateMemberWithPhoto(equipe, photo);
    }

    // ------------------- GET -------------------
    @GetMapping("/public")
    public ResponseEntity<Object> getAllMembers() {
        return equipeService.getAllMembers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getMemberById(@PathVariable Long id) {
        return equipeService.getMemberById(id);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Object> getRecentMembersForDashboard() {
        return equipeService.getRecentMembersForDashboard();
    }

    // ------------------- DELETE -------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteMember(@PathVariable Long id) {
        return equipeService.deleteMember(id);
    }
}
