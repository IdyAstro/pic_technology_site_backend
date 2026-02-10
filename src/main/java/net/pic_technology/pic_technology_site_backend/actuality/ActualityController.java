package net.pic_technology.pic_technology_site_backend.actuality;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/api/v1/actuality")
@RequiredArgsConstructor
public class ActualityController {

    @Autowired
    private ActualityService actualityService;
    private ActualityRepository actualityRepository;


    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<Object> createActuality(
            @RequestPart("actuality") Actuality actuality,
            @RequestPart(value = "image", required = false) MultipartFile image) {
        return actualityService.addActualityWithImage(actuality, image);
    }


    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<Object> updateActuality(
            @PathVariable Long id,
            @RequestPart("actuality") @Valid Actuality actuality,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        actuality.setId(id);
        return actualityService.updateActualityWithImage(actuality, image);
    }


    @GetMapping("/public")
    public ResponseEntity<Object> getAllActualities(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size
    ) {
        return actualityService.getAllActualities(page, size);
    }
    @GetMapping("/search")
    public ResponseEntity<Object> searchActualities(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size
    ) {
        return actualityService.searchActualities(keyword, page, size);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Object> getActualityById(@PathVariable Long id) {
        return actualityService.getActualityById(id);
    }


    @GetMapping("/dashboard")
    public ResponseEntity<Object> getRecentActualitiesForDashboard() {
        return actualityService.getRecentActualitiesForDashboard();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteActuality(@PathVariable Long id) {
        return actualityService.deleteActuality(id);
    }


}
