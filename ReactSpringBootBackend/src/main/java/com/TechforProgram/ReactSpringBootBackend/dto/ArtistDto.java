package com.TechforProgram.ReactSpringBootBackend.dto;

import java.util.List;

public class ArtistDto {
    private String id;
    private String name;
    private List<String> genres;
    private Integer popularity;
    private ExternalUrlsDto external_urls;
    private List<ImageDto> images;
    
    // Constructors
    public ArtistDto() {}
    
    public ArtistDto(String id, String name, List<String> genres, 
                    Integer popularity, ExternalUrlsDto external_urls, 
                    List<ImageDto> images) {
        this.id = id;
        this.name = name;
        this.genres = genres;
        this.popularity = popularity;
        this.external_urls = external_urls;
        this.images = images;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<String> getGenres() { return genres; }
    public void setGenres(List<String> genres) { this.genres = genres; }
    
    public Integer getPopularity() { return popularity; }
    public void setPopularity(Integer popularity) { this.popularity = popularity; }
    
    public ExternalUrlsDto getExternal_urls() { return external_urls; }
    public void setExternal_urls(ExternalUrlsDto external_urls) { this.external_urls = external_urls; }
    
    public List<ImageDto> getImages() { return images; }
    public void setImages(List<ImageDto> images) { this.images = images; }
}
