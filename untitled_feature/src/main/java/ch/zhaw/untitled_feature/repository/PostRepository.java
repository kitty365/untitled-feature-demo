package ch.zhaw.untitled_feature.repository;

import ch.zhaw.untitled_feature.model.Post;
import ch.zhaw.untitled_feature.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByArtistOrderByCreatedAtDesc(Artist artist);
    List<Post> findAllByOrderByCreatedAtDesc();
    List<Post> findByArtistIdOrderByCreatedAtDesc(Long artistId);
}