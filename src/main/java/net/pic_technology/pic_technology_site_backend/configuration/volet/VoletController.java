package net.pic_technology.pic_technology_site_backend.configuration.volet;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/config/volet")
public class VoletController {

    private final VoletService voletService;

    @PostMapping("/add")
    public ResponseEntity<Object> addVolet(@Valid @RequestBody Volet volet) {
        return voletService.addVolet(volet);
    }
    
    @GetMapping("/list")
    public ResponseEntity<Object> getAllVolet() {
        return voletService.getAllVolet();
    }
    
    @PutMapping("/update")
    public ResponseEntity<Object> updateVolet(@Valid @RequestBody Volet volet) {
        return voletService.updateVolet(volet);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteVolet(@PathVariable int id){
        return voletService.deleteVolet(id);
    }
    
}
