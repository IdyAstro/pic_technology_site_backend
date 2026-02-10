package net.pic_technology.pic_technology_site_backend.authentification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.dto.AuthRequestDTO;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/connect")
    public ResponseEntity<Object> connectAdministrteur(@Valid @RequestBody AuthRequestDTO authRequestDTO, HttpServletResponse response){
        return authService.connexion(authRequestDTO, response);
    }

    @GetMapping("/logout")
    public void logOutAdministrateur(HttpServletResponse response){
        authService.logOut(response);
    }
}
