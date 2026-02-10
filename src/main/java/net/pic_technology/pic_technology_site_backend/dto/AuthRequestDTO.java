package net.pic_technology.pic_technology_site_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequestDTO {

    @NotBlank(message = "L'email ne doit pas être vide")
    @Email(message = "Format d'email incorrecte")
    private String email;

    @NotBlank(message = "Le mot de passe ne doit pas être vide")
    private String motDePasse;
    
}
