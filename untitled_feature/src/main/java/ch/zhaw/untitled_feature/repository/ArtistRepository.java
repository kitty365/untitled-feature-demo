package ch.zhaw.untitled_feature.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.model.Genre;

// Hier musst du nichts schreiben, Spring erledigt das SQL für dich!
public interface ArtistRepository extends JpaRepository<Artist, Long> {

    @Query("SELECT DISTINCT a FROM Artist a LEFT JOIN FETCH a.genres")
    List<Artist> findAllWithGenres();

    // Findet einen Artist exakt über seinen Künstlernamen
    Optional<Artist> findByArtistName(String artistName);

    // Findet alle Artisten, deren Name ein bestimmtes Wort enthält (für die Suche)
    List<Artist> findByArtistNameContainingIgnoreCase(String keyword);

    // Findet Artisten anhand eines Genres (Wichtig für eure "Connect"-Idee)
    List<Artist> findByGenres_Name(String genreName);

    Optional<Artist> findByEmail(String email);

    @Query("SELECT DISTINCT a FROM Artist a JOIN a.genres g WHERE g IN :genres AND a.id <> :currentId")
    List<Artist> findPotentialMatches(@Param("genres") Set<Genre> genres, @Param("currentId") Long currentId);
}
