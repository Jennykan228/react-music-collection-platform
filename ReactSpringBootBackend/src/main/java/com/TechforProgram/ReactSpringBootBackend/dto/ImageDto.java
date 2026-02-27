package com.TechforProgram.ReactSpringBootBackend.dto;

public class ImageDto {
    private Integer height;
    private String url;
    private Integer width;
    
    // Constructors
    public ImageDto() {}
    
    public ImageDto(Integer height, String url, Integer width) {
        this.height = height;
        this.url = url;
        this.width = width;
    }
    
    // Getters and Setters
    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }
    
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    
    public Integer getWidth() { return width; }
    public void setWidth(Integer width) { this.width = width; }
}
