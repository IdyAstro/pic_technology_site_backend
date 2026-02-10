package net.pic_technology.pic_technology_site_backend.administrateur;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Administrateur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    private int id;
    @NotBlank(message = "Le nom ne doit pas être vide")
    private String nom;
    @NotBlank(message = "Le prenom ne doit pas être vide")
    private String prenom;
    @NotBlank(message = "L'email ne doit pas être vide")
    private String email;
    @NotBlank(message = "Le mot de passe ne doit pas être vide")
    private String motDePasse;


}
