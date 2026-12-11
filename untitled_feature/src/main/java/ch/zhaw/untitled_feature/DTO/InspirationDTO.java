package ch.zhaw.untitled_feature.DTO;

public class InspirationDTO {
    private String title;
    private String artist;
    private String producerName; // Das Herzstück für eure neue Idee
    private String imageUrl;
    private String description;
    private String geniusUrl;

    public InspirationDTO(String title, String artist, String producerName, String imageUrl, String description, String geniusUrl) {
        this.title = title;
        this.artist = artist;
        this.producerName = producerName;
        this.imageUrl = imageUrl;
        this.description = description;
        this.geniusUrl = geniusUrl;
    }

    // Getter
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getProducerName() { return producerName; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
    public String getGeniusUrl() { return geniusUrl; }
}