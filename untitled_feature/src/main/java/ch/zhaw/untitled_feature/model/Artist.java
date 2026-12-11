package ch.zhaw.untitled_feature.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Transient; 
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Artist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String artistName;

    @Column(unique = true)
    private String email;

    private String bio;
    private String profilePictureUrl;

    @Column(name = "password_hash", length = 255)
    private String passwordHash;

    @Column(name = "is_admin", nullable = false)
    private boolean isAdmin = false;

    @ManyToMany
    @JoinTable(
        name = "artist_genres", 
        joinColumns = @JoinColumn(name = "artist_id"), 
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();

    private LocalDateTime lastActivityCheck = LocalDateTime.now();

    // WICHTIG FÜR DEN ALGORITHMUS
    @Transient 
    private double similarityScore; 
}