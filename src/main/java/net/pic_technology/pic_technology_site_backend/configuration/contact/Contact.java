package net.pic_technology.pic_technology_site_backend.configuration.contact;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Email vide")
    private String email;
    @NotBlank(message = "Téléphone vide")
    private String telephone;
    @NotBlank(message = "Fix vide")
    private String fix ;
    @NotBlank(message = "adresse")
    private String adresse;
    @NotBlank(message = "Propos vide")
    @Lob
    private String propos;
    private String slogan;
    private String description;
    
}
