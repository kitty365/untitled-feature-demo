package ch.zhaw.untitled_feature.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ch.zhaw.untitled_feature.model.Genre;

    public interface GenreRepository extends JpaRepository<Genre, Long> {
        
    }


