package net.pic_technology.pic_technology_site_backend.Produits;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
public class Produits {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Le nom ne doit pas être vide")
    private String nom;
    @NotBlank(message = "L'url ne doit pas être vide")
    private String url;
    @NotBlank(message = "La description ne doit pas être vide")
    @Lob
    private String description;
    private String photoUrl;
    private boolean deleted = false;
}
