package net.pic_technology.pic_technology_site_backend.configuration.categorie;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import net.pic_technology.pic_technology_site_backend.configuration.volet.Volet;

@Data
@Entity
public class Categorie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Le titre ne doit pas être vide")
    private String titre;
    private boolean deleted = false;
    @ManyToOne
    private Volet volet;

    public Categorie() {
    }

    public Categorie(String titre, boolean deleted, Volet volet) {
        this.titre = titre;
        this.deleted = deleted;
        this.volet = volet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public Volet getVolet() {
        return volet;
    }

    public void setVolet(Volet volet) {
        this.volet = volet;
    }
}
