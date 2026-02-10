package net.pic_technology.pic_technology_site_backend.comment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import net.pic_technology.pic_technology_site_backend.actuality.Actuality;

import java.time.LocalDateTime;

@Entity
@Data
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le contenu du commentaire est obligatoire")
    @Column(length = 2000)
    private String content;

    @NotBlank(message = "Le nom de l'auteur est obligatoire")
    private String author;

    private LocalDateTime createdAt = LocalDateTime.now();

    // 🔗 Relation avec Actuality
    @ManyToOne
    @JoinColumn(name = "actuality_id")
    @JsonIgnoreProperties("comments")
    private Actuality actuality;

}
