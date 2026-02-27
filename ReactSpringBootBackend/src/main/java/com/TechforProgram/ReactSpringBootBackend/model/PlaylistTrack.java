package com.TechforProgram.ReactSpringBootBackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "playlist_tracks")
public class PlaylistTrack {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id", nullable = false)
    private Playlist playlist;
    
    @Column(name = "track_id", nullable = false)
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
    
    @Column(name = "added_date")
    private LocalDateTime addedDate;
    
    @Column(name = "position")
    private Integer position; // Track position in playlist
    
    // Constructors
    public PlaylistTrack() {
        this.addedDate = LocalDateTime.now();
    }
    
    public PlaylistTrack(Playlist playlist, String trackId, String trackName, 
                        String artistNames, String albumName, String albumImageUrl,
                        Long durationMs, String previewUrl, Integer position) {
        this();
        this.playlist = playlist;
        this.trackId = trackId;
        this.trackName = trackName;
        this.artistNames = artistNames;
        this.albumName = albumName;
        this.albumImageUrl = albumImageUrl;
        this.durationMs = durationMs;
        this.previewUrl = previewUrl;
        this.position = position;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Playlist getPlaylist() { return playlist; }
    public void setPlaylist(Playlist playlist) { this.playlist = playlist; }
    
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
    
    public LocalDateTime getAddedDate() { return addedDate; }
    public void setAddedDate(LocalDateTime addedDate) { this.addedDate = addedDate; }
    
    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }
}
