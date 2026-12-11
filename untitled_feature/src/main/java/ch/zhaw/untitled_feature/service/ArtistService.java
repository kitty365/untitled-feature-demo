package ch.zhaw.untitled_feature.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.repository.ArtistRepository;

@Service
public class ArtistService {

    @Autowired
    private ArtistRepository artistRepository;

    public List<Artist> getSimilarArtists(Long artistId) {
        Artist target = artistRepository.findById(artistId).orElse(null);

        // Wenn kein Artist gefunden oder keine Genres hinterlegt sind -> leere Liste
        if (target == null || target.getGenres() == null || target.getGenres().isEmpty()) {
            return List.of();
        }

        // 1. Hole nur Künstler, die überhaupt eine Schnittmenge haben (Performance!)
        List<Artist> candidates = artistRepository.findPotentialMatches(target.getGenres(), artistId);

        return candidates.stream()
                .map(candidate -> {
                    // Berechne Schnittmenge (Matches)
                    long intersection = candidate.getGenres().stream()
                            .filter(target.getGenres()::contains)
                            .count();

                    // Bedingung: Mindestens 2 Genres müssen gleich sein
                    if (intersection < 2) {
                        candidate.setSimilarityScore(0.0);
                        return candidate;
                    }

                    
                    // Jaccard-Koeffizient Algorithmus
                    // Score = Schnittmenge / (Genres A + Genres B - Schnittmenge)
                    double unionSize = (double) (target.getGenres().size() + candidate.getGenres().size()
                            - intersection);
                    candidate.setSimilarityScore(intersection / unionSize);

                    return candidate;
                })
                // Filter: Score muss > 0 sein (bedeutet automatisch: intersection >= 2)
                .filter(a -> a.getSimilarityScore() > 0)
                // Sortierung: Höchster Score zuerst
                .sorted((a, b) -> Double.compare(b.getSimilarityScore(), a.getSimilarityScore()))
                .limit(4)
                .collect(Collectors.toList());
    }
}