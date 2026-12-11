package ch.zhaw.untitled_feature.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import ch.zhaw.untitled_feature.DTO.InspirationDTO;

@Service
public class GeniusService {

    private final RestClient restClient;
    private final ObjectMapper mapper = new ObjectMapper();
    private final Random random = new Random();

    public GeniusService(@Value("${genius.api.token}") String apiToken) {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.genius.com")
                .defaultHeader("Authorization", "Bearer " + apiToken)
                .build();
    }

public InspirationDTO getRandomInspiration() {
    try {
        // 1. Die Liste der "Hidden Champions" & Legenden
        String[] producers = {
                "Rick Rubin", "Finneas", "Kevin Parker", "Metro Boomin", 
                "RedOne", "Dr. Dre", "Ludwig Göransson", "Linda Perry", 
                "Timbaland", "Max Martin", "Jack Antonoff", "Nile Rodgers", 
                "Pharrell Williams", "Mustard", "Shellback", "Benny Blanco", "Kenny Beats", "Justin Timberlake", "Mark Ronson", "Greg Kurstin", "BloodPop", "Sia Furler", "Diplo", "Zaytoven", "Dan Auerbach", "Kanye West", "Trent Reznor", "Mick Jagger", "Paul Epworth", "Danger Mouse", "Giorgio Moroder", "T Bone Burnett", "Rick Nowels", "Ryan Tedder", "The Neptunes", "Skrillex", "Zedd", "Calvin Harris"
        };
        
        // Zufälligen Producer aus der Liste wählen
        String selectedQuery = producers[random.nextInt(producers.length)];

        // Suche bei Genius starten (wir holen 15 Ergebnisse, um Auswahl für den Filter zu haben)
        JsonNode hits = mapper
                .readTree(restClient.get()
                        .uri("/search?q={q}&per_page=15", selectedQuery)
                        .retrieve()
                        .body(String.class))
                .path("response").path("hits");

        if (hits.isEmpty()) throw new Exception("Keine Hits gefunden");

        JsonNode selectedSong = null;
        String artistName = "";

        // --- SURPRISE-FILTER LOGIK ---
        // Wir versuchen bis zu 10-mal einen Song zu finden, bei dem Sänger != Producer
        for (int i = 0; i < 10; i++) {
            selectedSong = hits.get(random.nextInt(hits.size())).path("result");
            artistName = selectedSong.path("primary_artist").path("name").asText();

            // Wenn der Artist-Name den Producer-Namen NICHT enthält (z.B. Rihanna vs. Mustard)
            if (!artistName.toLowerCase().contains(selectedQuery.toLowerCase())) {
                break; 
            }
        }

        // 2. Tiefer graben: Song-Details & Producer-Credits laden
        String songId = selectedSong.path("id").asText();
        JsonNode songData = mapper
                .readTree(restClient.get()
                        .uri("/songs/{id}?text_format=plain", songId)
                        .retrieve()
                        .body(String.class))
                .path("response").path("song");

        // Den exakten Producer aus den Credits fischen (oft stehen dort mehrere)
        String finalProducer = selectedQuery; // Fallback
        JsonNode producerArtists = songData.path("producer_artists");
        if (producerArtists.isArray() && producerArtists.size() > 0) {
            finalProducer = producerArtists.get(0).path("name").asText();
        }

        // 3. "ABOUT" Text (Die Story zum Song) säubern
        String bio = songData.path("description").path("plain").asText();
        
        // Wenn kein Text da ist oder nur ein Platzhalter-Fragezeichen
        if (bio == null || bio.length() < 30 || bio.trim().equals("?")) {
            bio = "Ein massiver Track, der den unverkennbaren Sound von " + finalProducer + " in die Charts brachte. Ein perfektes Beispiel für modernes Songwriting.";
        } else {
            // Text kürzen, falls er zu lang für das UI ist
            if (bio.length() > 280) {
                bio = bio.substring(0, 277) + "...";
            }
        }

        // 4. Das fertige Paket (DTO) schnüren
        return new InspirationDTO(
                selectedSong.path("title").asText().toUpperCase(), // Titel in Caps für Studio-Look
                artistName,
                finalProducer,
                selectedSong.path("song_art_image_thumbnail_url").asText(),
                "ABOUT THE PRODUCTION\n\n" + bio,
                selectedSong.path("url").asText()
        );

    } catch (Exception e) {
        // Demo-Fallback mit echten Daten und lizenzfreiem Bild
        String[][] demos = {
            {"GET LUCKY", "Daft Punk", "Nile Rodgers",
             "https://images.unsplash.com/photo-1511379938547-c1f69419868d?w=400",
             "ABOUT THE PRODUCTION\n\nNile Rodgers brachte seinen unverkennbaren Gitarren-Funk in diesen Grammy-Hit. Ein Meisterwerk der Zusammenarbeit zwischen analogem Groove und digitaler Perfektion.",
             "https://genius.com/Daft-punk-get-lucky-lyrics"},
            {"BLINDING LIGHTS", "The Weeknd", "Max Martin",
             "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400",
             "ABOUT THE PRODUCTION\n\nMax Martin kreierte einen 80er-Synthie-Sound, der die Charts weltweit dominierte. Ein Beweis dafür, dass zeitlose Melodien nie aus der Mode kommen.",
             "https://genius.com/The-weeknd-blinding-lights-lyrics"},
            {"HAPPY", "Pharrell Williams", "Pharrell Williams",
             "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=400",
             "ABOUT THE PRODUCTION\n\nPharrell bewies mit diesem Track, dass Einfachheit und positive Energie reichen, um einen weltweiten Hit zu landen. Produziert für den Despicable Me 2 Soundtrack.",
             "https://genius.com/Pharrell-williams-happy-lyrics"},
        };
        String[] pick = demos[random.nextInt(demos.length)];
        return new InspirationDTO(pick[0], pick[1], pick[2], pick[3], pick[4], pick[5]);
    }
}}