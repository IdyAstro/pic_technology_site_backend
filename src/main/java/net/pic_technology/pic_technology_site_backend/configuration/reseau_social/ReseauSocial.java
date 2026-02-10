package net.pic_technology.pic_technology_site_backend.configuration.reseau_social;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class ReseauSocial {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Icone vide")
    private String icon;
    @NotBlank(message = "Url vide")
    private String url;
    private boolean deleted = false;

}
