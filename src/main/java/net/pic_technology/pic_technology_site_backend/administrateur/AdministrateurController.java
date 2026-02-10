package net.pic_technology.pic_technology_site_backend.administrateur;

import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.dto.AdministrateurDTO;
import net.pic_technology.pic_technology_site_backend.dto.PwdDTO;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/administrateur")
public class AdministrateurController {
    
    private final AdministrateurService administrateurService;

    @GetMapping("/collect")
    public ResponseEntity<Object> getCurrentAdmin(){
        return administrateurService.getMe();
    }

    @PutMapping("/update")
    public ResponseEntity<Object> updateAdministrateur(@Valid @RequestBody AdministrateurDTO administrateurDTO) {
        return administrateurService.updateMe(administrateurDTO);
    }

    @PutMapping("/updatePwd")
    public ResponseEntity<Object> updatePassword(@Valid @RequestBody PwdDTO pwdDTO) throws BadRequestException {
        return administrateurService.changePwd(pwdDTO);
    }

}
