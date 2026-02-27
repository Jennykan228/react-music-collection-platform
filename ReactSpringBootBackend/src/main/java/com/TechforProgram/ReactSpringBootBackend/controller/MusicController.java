package com.TechforProgram.ReactSpringBootBackend.controller;

import com.TechforProgram.ReactSpringBootBackend.dto.*;
import com.TechforProgram.ReactSpringBootBackend.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/music")
public class MusicController {
    
    @Autowired
    private MusicService musicService;
    
    // Spotify API Integration
    @GetMapping("/search")
    public ResponseEntity<SpotifySearchResponseDto> searchTracks(
            @RequestParam("q") String query,
            @RequestParam(value = "type", defaultValue = "track,artist,album") String type,
            @RequestParam(value = "limit", defaultValue = "20") Integer limit,
            @RequestParam(value = "offset", defaultValue = "0") Integer offset) {
        
        SpotifySearchResponseDto response = musicService.searchTracks(query, type, limit, offset);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/tracks/{trackId}")
    public ResponseEntity<TrackDto> getTrackDetails(@PathVariable String trackId) {
        TrackDto track = musicService.getTrackDetails(trackId);
        return ResponseEntity.ok(track);
    }
    
    @GetMapping("/artists/{artistId}")
    public ResponseEntity<ArtistDto> getArtistDetails(@PathVariable String artistId) {
        ArtistDto artist = musicService.getArtistDetails(artistId);
        return ResponseEntity.ok(artist);
    }
    
    @GetMapping("/albums/{albumId}")
    public ResponseEntity<AlbumDto> getAlbumDetails(@PathVariable String albumId) {
        AlbumDto album = musicService.getAlbumDetails(albumId);
        return ResponseEntity.ok(album);
    }
    
    // Favorites Management
    @GetMapping("/favorites")
    public ResponseEntity<List<TrackDto>> getFavorites() {
        List<TrackDto> favorites = musicService.getFavorites();
        return ResponseEntity.ok(favorites);
    }
    
    @PostMapping("/favorites")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> addToFavorites(@RequestBody TrackDto track) {
        musicService.addToFavorites(track);
        return ResponseEntity.status(HttpStatus.CREATED).body("Track added to favorites successfully");
    }
    
    @DeleteMapping("/favorites/{trackId}")
    public ResponseEntity<String> removeFromFavorites(@PathVariable String trackId) {
        musicService.removeFromFavorites(trackId);
        return ResponseEntity.ok("Track removed from favorites successfully");
    }
    
    @GetMapping("/favorites/{trackId}/check")
    public ResponseEntity<Boolean> isFavorite(@PathVariable String trackId) {
        boolean isFavorite = musicService.isFavorite(trackId);
        return ResponseEntity.ok(isFavorite);
    }
    
    // Playlist Management
    @GetMapping("/playlists")
    public ResponseEntity<List<PlaylistDto>> getPlaylists() {
        List<PlaylistDto> playlists = musicService.getPlaylists();
        return ResponseEntity.ok(playlists);
    }
    
    @PostMapping("/playlists")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<PlaylistDto> createPlaylist(@RequestBody PlaylistDto playlist) {
        PlaylistDto createdPlaylist = musicService.createPlaylist(playlist);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPlaylist);
    }
    
    @PutMapping("/playlists/{playlistId}")
    public ResponseEntity<PlaylistDto> updatePlaylist(
            @PathVariable String playlistId, 
            @RequestBody PlaylistDto playlist) {
        PlaylistDto updatedPlaylist = musicService.updatePlaylist(playlistId, playlist);
        return ResponseEntity.ok(updatedPlaylist);
    }
    
    @DeleteMapping("/playlists/{playlistId}")
    public ResponseEntity<String> deletePlaylist(@PathVariable String playlistId) {
        musicService.deletePlaylist(playlistId);
        return ResponseEntity.ok("Playlist deleted successfully");
    }
    
    @PostMapping("/playlists/{playlistId}/tracks")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> addTrackToPlaylist(
            @PathVariable String playlistId, 
            @RequestBody TrackDto track) {
        musicService.addTrackToPlaylist(playlistId, track);
        return ResponseEntity.status(HttpStatus.CREATED).body("Track added to playlist successfully");
    }
    
    @DeleteMapping("/playlists/{playlistId}/tracks/{trackId}")
    public ResponseEntity<String> removeTrackFromPlaylist(
            @PathVariable String playlistId, 
            @PathVariable String trackId) {
        musicService.removeTrackFromPlaylist(playlistId, trackId);
        return ResponseEntity.ok("Track removed from playlist successfully");
    }
    
    // Recommendations
    @GetMapping("/recommendations")
    public ResponseEntity<List<TrackDto>> getRecommendations(
            @RequestParam(value = "seed_tracks", required = false) String seedTracks,
            @RequestParam(value = "seed_artists", required = false) String seedArtists,
            @RequestParam(value = "seed_genres", required = false) String seedGenres) {
        
        List<TrackDto> recommendations = musicService.getRecommendations(seedTracks, seedArtists, seedGenres);
        return ResponseEntity.ok(recommendations);
    }
    
    // Top Tracks and Artists
    @GetMapping("/top/tracks")
    public ResponseEntity<List<TrackDto>> getTopTracks(
            @RequestParam(value = "time_range", defaultValue = "medium_term") String timeRange) {
        List<TrackDto> topTracks = musicService.getTopTracks(timeRange);
        return ResponseEntity.ok(topTracks);
    }
    
    @GetMapping("/top/artists")
    public ResponseEntity<List<ArtistDto>> getTopArtists(
            @RequestParam(value = "time_range", defaultValue = "medium_term") String timeRange) {
        List<ArtistDto> topArtists = musicService.getTopArtists(timeRange);
        return ResponseEntity.ok(topArtists);
    }
    
    // Music Collection Overview
    @GetMapping("/collection")
    public ResponseEntity<Object> getMusicCollection() {
        Object collection = musicService.getMusicCollection();
        return ResponseEntity.ok(collection);
    }

    // Add these new endpoints to MusicController

    @GetMapping("/charts/top-tracks")
    public ResponseEntity<List<TrackDto>> getGlobalTopTracks(
            @RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        List<TrackDto> topTracks = musicService.getGlobalTopTracks(limit);
        return ResponseEntity.ok(topTracks);
    }

    @GetMapping("/charts/top-artists")
    public ResponseEntity<List<ArtistDto>> getGlobalTopArtists(
            @RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        List<ArtistDto> topArtists = musicService.getGlobalTopArtists(limit);
        return ResponseEntity.ok(topArtists);
    }

    @GetMapping("/charts/new-releases")
    public ResponseEntity<List<AlbumDto>> getNewReleases(
            @RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        List<AlbumDto> newReleases = musicService.getNewReleases(limit);
        return ResponseEntity.ok(newReleases);
    }

}
