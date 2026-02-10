package net.pic_technology.pic_technology_site_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AdministrateurDTO {
    @NotBlank(message = "Le nom ne doit pas être vide")
    private String nom;
    @NotBlank(message = "Le prenom ne doit pas être vide")
    private String prenom;
    @NotBlank(message = "L'email ne doit pas être vide")
    private String email;
}
