package net.pic_technology.pic_technology_site_backend.comment;

import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.actuality.Actuality;
import net.pic_technology.pic_technology_site_backend.actuality.ActualityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ActualityRepository actualityRepository;

    // 📥 Récupérer les commentaires
    public List<Comment> getCommentsByActuality(Long id) {
        Actuality actuality = actualityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Actualité introuvable"));

        return commentRepository.findByActuality(actuality);
    }



    // 📤 Ajouter un commentaire
    public Comment addComment(Long actualityId, Comment comment) {

        Actuality actuality = actualityRepository.findById(actualityId)
                .orElseThrow(() -> new RuntimeException("Actualité introuvable"));

        comment.setActuality(actuality);

        return commentRepository.save(comment);
    }

}
