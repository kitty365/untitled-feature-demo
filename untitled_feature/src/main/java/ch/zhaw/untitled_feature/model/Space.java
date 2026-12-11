package ch.zhaw.untitled_feature.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Space {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Name der Kollaboration (z.B. "Summer Hit 2026")
    private String description;
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToMany
    @JoinTable(name = "space_members", joinColumns = @JoinColumn(name = "space_id"), inverseJoinColumns = @JoinColumn(name = "artist_id"))
    private Set<Artist> members = new HashSet<>();

    // Hilfsmethode zum Hinzufügen von Mitgliedern
    public void addMember(Artist artist) {
        if (!this.members.contains(artist)) {
            this.members.add(artist);
        }
    }
    @jakarta.persistence.OneToMany(mappedBy = "space", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ch.zhaw.untitled_feature.model.Message> messages = new ArrayList<>();
}