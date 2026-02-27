package com.TechforProgram.ReactSpringBootBackend.dto;

import java.util.List;
import java.time.LocalDateTime;

public class TrackDto {
    private String id;
    private String name;
    private List<ArtistDto> artists;
    private AlbumDto album;
    private Long duration_ms;
    private String preview_url;
    private ExternalUrlsDto external_urls;
    private Integer popularity;
    private Boolean explicit;
    private Boolean is_favorite;
    private LocalDateTime added_date;
    
    // Constructors
    public TrackDto() {}
    
    public TrackDto(String id, String name, List<ArtistDto> artists, AlbumDto album,
                   Long duration_ms, String preview_url, ExternalUrlsDto external_urls,
                   Integer popularity, Boolean explicit) {
        this.id = id;
        this.name = name;
        this.artists = artists;
        this.album = album;
        this.duration_ms = duration_ms;
        this.preview_url = preview_url;
        this.external_urls = external_urls;
        this.popularity = popularity;
        this.explicit = explicit;
        this.is_favorite = false;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<ArtistDto> getArtists() { return artists; }
    public void setArtists(List<ArtistDto> artists) { this.artists = artists; }
    
    public AlbumDto getAlbum() { return album; }
    public void setAlbum(AlbumDto album) { this.album = album; }
    
    public Long getDuration_ms() { return duration_ms; }
    public void setDuration_ms(Long duration_ms) { this.duration_ms = duration_ms; }
    
    public String getPreview_url() { return preview_url; }
    public void setPreview_url(String preview_url) { this.preview_url = preview_url; }
    
    public ExternalUrlsDto getExternal_urls() { return external_urls; }
    public void setExternal_urls(ExternalUrlsDto external_urls) { this.external_urls = external_urls; }
    
    public Integer getPopularity() { return popularity; }
    public void setPopularity(Integer popularity) { this.popularity = popularity; }
    
    public Boolean getExplicit() { return explicit; }
    public void setExplicit(Boolean explicit) { this.explicit = explicit; }
    
    public Boolean getIs_favorite() { return is_favorite; }
    public void setIs_favorite(Boolean is_favorite) { this.is_favorite = is_favorite; }
    
    public LocalDateTime getAdded_date() { return added_date; }
    public void setAdded_date(LocalDateTime added_date) { this.added_date = added_date; }
}
