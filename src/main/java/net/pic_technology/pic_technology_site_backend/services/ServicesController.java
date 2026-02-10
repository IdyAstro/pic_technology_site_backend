package net.pic_technology.pic_technology_site_backend.services;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@Slf4j
public class ServicesController {

    private final ServicesService servicesService;

    /* ===================== AJOUT ===================== */
    @PostMapping(
            value = "/service/add",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Object> createService(
            @RequestPart("service") @Valid Services services,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        return servicesService.addServices(services, image);
    }

    /* ===================== LISTES ===================== */
    @GetMapping("/public/service/list")
    public ResponseEntity<Object> getAllServices() {
        return servicesService.getAllServices();
    }

    @GetMapping("/public/service/filter")
    public ResponseEntity<Object> getAllServices(
            @RequestParam(value = "v", required = false, defaultValue = "0") int idVolet,
            @RequestParam(value = "c", required = false, defaultValue = "0") int idCategorie
    ) {
        return servicesService.getServiceByIdVoletAndIdCategorie(idVolet, idCategorie);
    }

    // 🔹 Services dont la catégorie a volet_id = 1
    @GetMapping("/public/service/volet1")
    public ResponseEntity<Object> getServicesVolet1() {
        return servicesService.getServicesVolet1();
    }

    @GetMapping("/service/dasboard")
    public ResponseEntity<Object> getDataForDashboard() {
        return servicesService.getDataForDashboard();
    }

    @GetMapping("/public/service/accueil")
    public ResponseEntity<Object> getServiceAccueilPage() {
        return servicesService.getServiceSiteAccueilPage();
    }

    // 🔹 Menu services
    @GetMapping("/public/service/menu")
    public ResponseEntity<Object> getServiceMenu() {
        return servicesService.getServiceMenu();
    }

    /* ===================== MODIFICATION ===================== */
    @PutMapping(
            value = "/service/update",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Object> updateService(
            @RequestPart("service") @Valid Services services,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        return servicesService.updateServices(services, image);
    }

    /* ===================== SUPPRESSION ===================== */
    @DeleteMapping("/service/delete/{id}")
    public ResponseEntity<Object> deleteService(@PathVariable int id) {
        return servicesService.deleteServices(id);
    }
}
