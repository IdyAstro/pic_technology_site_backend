package net.pic_technology.pic_technology_site_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactMsgDTO {
    
    @NotBlank(message = "Prenom vide")
    private String prenom;
    @NotBlank(message = "Nom vide")
    private String nom;
    @NotBlank(message = "Email vide")
    private String email;
    @NotBlank(message = "Téléphone vide")
    private String telephone;
    @NotBlank(message = "Sujet vide")
    private String sujet;
    @NotBlank(message = "Message vide")
    private String message;

}
