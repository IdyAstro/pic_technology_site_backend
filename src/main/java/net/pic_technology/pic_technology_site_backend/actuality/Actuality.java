package net.pic_technology.pic_technology_site_backend.actuality;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import net.pic_technology.pic_technology_site_backend.comment.Comment;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Actuality {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de l'évènement est obligatoire")
    private String nom;

    @NotBlank(message = "Le contenu est une requisition")
    @Column(length = 5000)
    private String content;

    // URL de l'image originale
    private String imageUrl;

    // URL du thumbnail (image optimisée pour les cartes)
    private String thumbnailUrl;

    private LocalDateTime publishedAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "actuality", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments;

}
