package ch.zhaw.untitled_feature.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;


@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;
    
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String lyrics;
    
    private String mp3Url;
    private String locationName;
    private Double latitude;
    private Double longitude;
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Korrigierter Maps-Link
    public String getMapsUrl() {
        if (latitude != null && longitude != null) {
            return "https://www.google.com/maps/search/?api=1&query=" + latitude + "," + longitude;
        }
        return null;
    }
}