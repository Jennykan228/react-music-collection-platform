package com.TechforProgram.ReactSpringBootBackend.dto;

import java.util.List;

public class AlbumDto {
    private String id;
    private String name;
    private List<ArtistDto> artists;
    private String release_date;
    private Integer total_tracks;
    private List<ImageDto> images;
    private ExternalUrlsDto external_urls;
    
    // Constructors
    public AlbumDto() {}
    
    public AlbumDto(String id, String name, List<ArtistDto> artists, 
                   String release_date, Integer total_tracks, 
                   List<ImageDto> images, ExternalUrlsDto external_urls) {
        this.id = id;
        this.name = name;
        this.artists = artists;
        this.release_date = release_date;
        this.total_tracks = total_tracks;
        this.images = images;
        this.external_urls = external_urls;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<ArtistDto> getArtists() { return artists; }
    public void setArtists(List<ArtistDto> artists) { this.artists = artists; }
    
    public String getRelease_date() { return release_date; }
    public void setRelease_date(String release_date) { this.release_date = release_date; }
    
    public Integer getTotal_tracks() { return total_tracks; }
    public void setTotal_tracks(Integer total_tracks) { this.total_tracks = total_tracks; }
    
    public List<ImageDto> getImages() { return images; }
    public void setImages(List<ImageDto> images) { this.images = images; }
    
    public ExternalUrlsDto getExternal_urls() { return external_urls; }
    public void setExternal_urls(ExternalUrlsDto external_urls) { this.external_urls = external_urls; }
}
