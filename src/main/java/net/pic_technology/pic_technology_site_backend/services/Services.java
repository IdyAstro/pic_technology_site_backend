package net.pic_technology.pic_technology_site_backend.services;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.pic_technology.pic_technology_site_backend.configuration.categorie.Categorie;

@Entity
@Data
@Getter @Setter @NoArgsConstructor
public class Services {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Le nom ne doit pas être vide")
    @Column(length = 5000)
    private String nom;
    private boolean deleted = false;
    private String photoUrl;
    @ManyToOne
    private Categorie categorie;
    
}
