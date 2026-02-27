package com.TechforProgram.ReactSpringBootBackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tracks")
public class Track {
    
    @Id
    private String id; // Spotify track ID
    
    @Column(nullable = false)
    private String name;
    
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
    
    @Column(name = "album_id")
    private String albumId;
    
    @Column(name = "album_name")
    private String albumName;
    
    @Column(name = "album_image_url")
    private String albumImageUrl;
    
    @Column(name = "artist_names", length = 1000)
    private String artistNames; // JSON string of artist names
    
    @Column(name = "artist_ids", length = 1000)
    private String artistIds; // JSON string of artist IDs
    
    // Constructors
    public Track() {
        this.addedDate = LocalDateTime.now();
    }
    
    public Track(String id, String name, Long durationMs, String previewUrl, 
                 String spotifyUrl, Integer popularity, Boolean explicit,
                 String albumId, String albumName, String albumImageUrl,
                 String artistNames, String artistIds) {
        this();
        this.id = id;
        this.name = name;
        this.durationMs = durationMs;
        this.previewUrl = previewUrl;
        this.spotifyUrl = spotifyUrl;
        this.popularity = popularity;
        this.explicit = explicit;
        this.albumId = albumId;
        this.albumName = albumName;
        this.albumImageUrl = albumImageUrl;
        this.artistNames = artistNames;
        this.artistIds = artistIds;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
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
    
    public String getAlbumId() { return albumId; }
    public void setAlbumId(String albumId) { this.albumId = albumId; }
    
    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { this.albumName = albumName; }
    
    public String getAlbumImageUrl() { return albumImageUrl; }
    public void setAlbumImageUrl(String albumImageUrl) { this.albumImageUrl = albumImageUrl; }
    
    public String getArtistNames() { return artistNames; }
    public void setArtistNames(String artistNames) { this.artistNames = artistNames; }
    
    public String getArtistIds() { return artistIds; }
    public void setArtistIds(String artistIds) { this.artistIds = artistIds; }
}
