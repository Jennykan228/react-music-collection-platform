package com.TechforProgram.ReactSpringBootBackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "favorite_tracks")
public class FavoriteTrack {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "track_id", nullable = false, unique = true)
    private String trackId; // Spotify track ID
    
    @Column(name = "track_name")
    private String trackName;
    
    @Column(name = "artist_names", length = 1000)
    private String artistNames;
    
    @Column(name = "album_name")
    private String albumName;
    
    @Column(name = "album_image_url")
    private String albumImageUrl;
    
    @Column(name = "duration_ms")
    private Long durationMs;
    
    @Column(name = "preview_url")
    private String previewUrl;
    
    @Column(name = "spotify_url")
    private String spotifyUrl;
    
    @Column
    private Integer popularity;
    
    @Column
    private Boolean explicit;
    
    @Column(name = "added_date")
    private LocalDateTime addedDate;
    
    @Column(name = "user_id")
    private String userId; // For future user management
    
    // Constructors
    public FavoriteTrack() {
        this.addedDate = LocalDateTime.now();
    }
    
    public FavoriteTrack(String trackId, String trackName, String artistNames, 
                        String albumName, String albumImageUrl, Long durationMs,
                        String previewUrl, String spotifyUrl, Integer popularity, 
                        Boolean explicit) {
        this();
        this.trackId = trackId;
        this.trackName = trackName;
        this.artistNames = artistNames;
        this.albumName = albumName;
        this.albumImageUrl = albumImageUrl;
        this.durationMs = durationMs;
        this.previewUrl = previewUrl;
        this.spotifyUrl = spotifyUrl;
        this.popularity = popularity;
        this.explicit = explicit;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }
    
    public String getTrackName() { return trackName; }
    public void setTrackName(String trackName) { this.trackName = trackName; }
    
    public String getArtistNames() { return artistNames; }
    public void setArtistNames(String artistNames) { this.artistNames = artistNames; }
    
    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { this.albumName = albumName; }
    
    public String getAlbumImageUrl() { return albumImageUrl; }
    public void setAlbumImageUrl(String albumImageUrl) { this.albumImageUrl = albumImageUrl; }
    
    public Long getDurationMs() { return durationMs; }
    public void setDurationMs(Long durationMs) { this.durationMs = durationMs; }
    
    public String getPreviewUrl() { return previewUrl; }
    public void setPreviewUrl(String previewUrl) { this.previewUrl = previewUrl; }
    
    public String getSpotifyUrl() { return spotifyUrl; }
    public void setSpotifyUrl(String spotifyUrl) { this.spotifyUrl = spotifyUrl; }
    
    public Integer getPopularity() { return popularity; }
    public void setPopularity(Integer popularity) { this.popularity = popularity; }
    
    public Boolean getExplicit() { return explicit; }
    public void setExplicit(Boolean explicit) { this.explicit = explicit; }
    
    public LocalDateTime getAddedDate() { return addedDate; }
    public void setAddedDate(LocalDateTime addedDate) { this.addedDate = addedDate; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
