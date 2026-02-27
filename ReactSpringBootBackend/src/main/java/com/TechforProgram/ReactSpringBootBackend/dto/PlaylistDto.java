package com.TechforProgram.ReactSpringBootBackend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class PlaylistDto {
    private String id;
    private String name;
    private String description;
    private List<TrackDto> tracks;
    private LocalDateTime created_date;
    private LocalDateTime updated_date;
    private Boolean is_public;
    private String image_url;
    
    // Constructors
    public PlaylistDto() {}
    
    public PlaylistDto(String id, String name, String description, List<TrackDto> tracks,
                      LocalDateTime created_date, LocalDateTime updated_date, 
                      Boolean is_public, String image_url) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.tracks = tracks;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.is_public = is_public;
        this.image_url = image_url;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public List<TrackDto> getTracks() { return tracks; }
    public void setTracks(List<TrackDto> tracks) { this.tracks = tracks; }
    
    public LocalDateTime getCreated_date() { return created_date; }
    public void setCreated_date(LocalDateTime created_date) { this.created_date = created_date; }
    
    public LocalDateTime getUpdated_date() { return updated_date; }
    public void setUpdated_date(LocalDateTime updated_date) { this.updated_date = updated_date; }
    
    public Boolean getIs_public() { return is_public; }
    public void setIs_public(Boolean is_public) { this.is_public = is_public; }
    
    public String getImage_url() { return image_url; }
    public void setImage_url(String image_url) { this.image_url = image_url; }
}
