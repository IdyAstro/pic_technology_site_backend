package net.pic_technology.pic_technology_site_backend.comment;

import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.actuality.ActualityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/actuality")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final ActualityService actualityService;

    // 📥 Charger commentaires
    @GetMapping("/{id}/comments")
    public List<Comment> getComments(@PathVariable Long id) {
        return commentService.getCommentsByActuality(id);
    }

    // 📤 Ajouter commentaire
    @PostMapping("/{id}/comments")
    public Comment addComment(
            @PathVariable Long id,
            @RequestBody Comment comment
    ) {
        return commentService.addComment(id, comment);
    }
}
