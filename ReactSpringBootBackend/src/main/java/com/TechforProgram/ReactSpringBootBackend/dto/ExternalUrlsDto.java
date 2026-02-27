package com.TechforProgram.ReactSpringBootBackend.dto;

public class ExternalUrlsDto {
    private String spotify;
    
    // Constructors
    public ExternalUrlsDto() {}
    
    public ExternalUrlsDto(String spotify) {
        this.spotify = spotify;
    }
    
    // Getters and Setters
    public String getSpotify() { return spotify; }
    public void setSpotify(String spotify) { this.spotify = spotify; }
}
