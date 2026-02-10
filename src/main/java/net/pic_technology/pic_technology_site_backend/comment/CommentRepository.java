package net.pic_technology.pic_technology_site_backend.comment;

import net.pic_technology.pic_technology_site_backend.actuality.Actuality;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByActualityIdOrderByCreatedAtDesc(Long actualityId);

    List<Comment> findByActuality(Actuality actuality);
}
