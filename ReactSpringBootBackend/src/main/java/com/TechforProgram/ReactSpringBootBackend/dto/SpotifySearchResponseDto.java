package com.TechforProgram.ReactSpringBootBackend.dto;

import java.util.List;

public class SpotifySearchResponseDto {
    private TracksDto tracks;
    private ArtistsDto artists;
    private AlbumsDto albums;
    
    // Constructors
    public SpotifySearchResponseDto() {}
    
    public SpotifySearchResponseDto(TracksDto tracks, ArtistsDto artists, AlbumsDto albums) {
        this.tracks = tracks;
        this.artists = artists;
        this.albums = albums;
    }
    
    // Getters and Setters
    public TracksDto getTracks() { return tracks; }
    public void setTracks(TracksDto tracks) { this.tracks = tracks; }
    
    public ArtistsDto getArtists() { return artists; }
    public void setArtists(ArtistsDto artists) { this.artists = artists; }
    
    public AlbumsDto getAlbums() { return albums; }
    public void setAlbums(AlbumsDto albums) { this.albums = albums; }
    
    // Inner classes for search results
    public static class TracksDto {
        private List<TrackDto> items;
        private Integer total;
        private Integer limit;
        private Integer offset;
        
        public TracksDto() {}
        
        public TracksDto(List<TrackDto> items, Integer total, Integer limit, Integer offset) {
            this.items = items;
            this.total = total;
            this.limit = limit;
            this.offset = offset;
        }
        
        // Getters and Setters
        public List<TrackDto> getItems() { return items; }
        public void setItems(List<TrackDto> items) { this.items = items; }
        
        public Integer getTotal() { return total; }
        public void setTotal(Integer total) { this.total = total; }
        
        public Integer getLimit() { return limit; }
        public void setLimit(Integer limit) { this.limit = limit; }
        
        public Integer getOffset() { return offset; }
        public void setOffset(Integer offset) { this.offset = offset; }
    }
    
    public static class ArtistsDto {
        private List<ArtistDto> items;
        private Integer total;
        private Integer limit;
        private Integer offset;
        
        public ArtistsDto() {}
        
        public ArtistsDto(List<ArtistDto> items, Integer total, Integer limit, Integer offset) {
            this.items = items;
            this.total = total;
            this.limit = limit;
            this.offset = offset;
        }
        
        // Getters and Setters
        public List<ArtistDto> getItems() { return items; }
        public void setItems(List<ArtistDto> items) { this.items = items; }
        
        public Integer getTotal() { return total; }
        public void setTotal(Integer total) { this.total = total; }
        
        public Integer getLimit() { return limit; }
        public void setLimit(Integer limit) { this.limit = limit; }
        
        public Integer getOffset() { return offset; }
        public void setOffset(Integer offset) { this.offset = offset; }
    }
    
    public static class AlbumsDto {
        private List<AlbumDto> items;
        private Integer total;
        private Integer limit;
        private Integer offset;
        
        public AlbumsDto() {}
        
        public AlbumsDto(List<AlbumDto> items, Integer total, Integer limit, Integer offset) {
            this.items = items;
            this.total = total;
            this.limit = limit;
            this.offset = offset;
        }
        
        // Getters and Setters
        public List<AlbumDto> getItems() { return items; }
        public void setItems(List<AlbumDto> items) { this.items = items; }
        
        public Integer getTotal() { return total; }
        public void setTotal(Integer total) { this.total = total; }
        
        public Integer getLimit() { return limit; }
        public void setLimit(Integer limit) { this.limit = limit; }
        
        public Integer getOffset() { return offset; }
        public void setOffset(Integer offset) { this.offset = offset; }
    }
}
