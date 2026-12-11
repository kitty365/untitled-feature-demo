package ch.zhaw.untitled_feature.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @NoArgsConstructor
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;
    private String fileName; // Name der MP3-Datei
    private String fileUrl;  // Pfad zur Datei auf dem Server
    private LocalDateTime sentAt = LocalDateTime.now();

    @ManyToOne
    private Space space;

    @ManyToOne
    private Artist sender;

    // Name wird gespeichert, damit er auch nach User-Löschung sichtbar bleibt
    private String senderName;
}