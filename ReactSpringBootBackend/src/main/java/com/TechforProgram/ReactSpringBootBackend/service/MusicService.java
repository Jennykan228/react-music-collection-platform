package com.TechforProgram.ReactSpringBootBackend.service;

import com.TechforProgram.ReactSpringBootBackend.dto.*;
import com.TechforProgram.ReactSpringBootBackend.model.*;
import com.TechforProgram.ReactSpringBootBackend.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.BodyInserters;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MusicService {
    
    @Autowired
    private FavoriteTrackRepository favoriteTrackRepository;
    
    @Autowired
    private PlaylistRepository playlistRepository;
    
    @Autowired
    private PlaylistTrackRepository playlistTrackRepository;
    
    @Value("${spotify.client.id}")
    private String clientId;
    
    @Value("${spotify.client.secret}")
    private String clientSecret;
    
    @Value("${spotify.api.base-url}")
    private String spotifyApiBaseUrl;
    
    @Value("${spotify.auth.url}")
    private String spotifyAuthUrl;
    
    @Value("${spotify.redirect.uri}")
    private String redirectUri;
    
    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    private String accessToken;
    private LocalDateTime tokenExpiryTime;
    private static final Logger logger = LoggerFactory.getLogger(MusicService.class);
    private final WebClient spotifyWebClient;
    
    public MusicService() {
        this.webClient = WebClient.builder().build();
         this.spotifyWebClient = WebClient.builder().build(); // Add this line
        this.objectMapper = new ObjectMapper();
    }
    
    // Spotify API Integration Methods
    private String getAccessToken() {
        if (accessToken == null || tokenExpiryTime == null || LocalDateTime.now().isAfter(tokenExpiryTime)) {
            refreshAccessToken();
        }
        return accessToken;
    }
    
    private void refreshAccessToken() {
        try {
            String credentials = Base64.getEncoder().encodeToString((clientId + ":" + clientSecret).getBytes());
            
            String response = webClient.post()
                .uri(spotifyAuthUrl)
                .header("Authorization", "Basic " + credentials)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .body(BodyInserters.fromFormData("grant_type", "client_credentials"))
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            JsonNode jsonNode = objectMapper.readTree(response);
            accessToken = jsonNode.get("access_token").asText();
            int expiresIn = jsonNode.get("expires_in").asInt();
            tokenExpiryTime = LocalDateTime.now().plusSeconds(expiresIn - 60); // Refresh 1 minute early
            
        } catch (Exception e) {
            System.err.println("Error refreshing Spotify access token: " + e.getMessage());
            // For development, provide mock data when Spotify API is not available
            accessToken = "mock_token";
            tokenExpiryTime = LocalDateTime.now().plusHours(1);
        }
    }
    
    public SpotifySearchResponseDto searchTracks(String query, String type, Integer limit, Integer offset) {
        try {
            String url = spotifyApiBaseUrl + "/search?q=" + query + "&type=" + type + 
                        "&limit=" + limit + "&offset=" + offset;
            
            String response = webClient.get()
                .uri(url)
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            return parseSpotifySearchResponse(response);
            
        } catch (Exception e) {
            System.err.println("Error searching tracks: " + e.getMessage());
            // Return mock data for development
            return createMockSearchResponse(query);
        }
    }
    
    public TrackDto getTrackDetails(String trackId) {
        try {
            String url = spotifyApiBaseUrl + "/tracks/" + trackId;
            
            String response = webClient.get()
                .uri(url)
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            return parseTrackFromJson(objectMapper.readTree(response));
            
        } catch (Exception e) {
            System.err.println("Error getting track details: " + e.getMessage());
            return createMockTrack(trackId);
        }
    }
    
    public ArtistDto getArtistDetails(String artistId) {
        try {
            String url = spotifyApiBaseUrl + "/artists/" + artistId;
            
            String response = webClient.get()
                .uri(url)
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            return parseArtistFromJson(objectMapper.readTree(response));
            
        } catch (Exception e) {
            System.err.println("Error getting artist details: " + e.getMessage());
            return createMockArtist(artistId);
        }
    }
    
    public AlbumDto getAlbumDetails(String albumId) {
        try {
            String url = spotifyApiBaseUrl + "/albums/" + albumId;
            
            String response = webClient.get()
                .uri(url)
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            return parseAlbumFromJson(objectMapper.readTree(response));
            
        } catch (Exception e) {
            System.err.println("Error getting album details: " + e.getMessage());
            return createMockAlbum(albumId);
        }
    }
    
    // Favorites Management
    public List<TrackDto> getFavorites() {
        List<FavoriteTrack> favorites = favoriteTrackRepository.findAllByOrderByAddedDateDesc();
        return favorites.stream()
            .map(this::convertToTrackDto)
            .collect(Collectors.toList());
    }
    
    public void addToFavorites(TrackDto track) {
        if (!favoriteTrackRepository.existsByTrackId(track.getId())) {
            FavoriteTrack favorite = new FavoriteTrack();
            favorite.setTrackId(track.getId());
            favorite.setTrackName(track.getName());
            favorite.setArtistNames(track.getArtists().stream()
                .map(ArtistDto::getName)
                .collect(Collectors.joining(", ")));
            favorite.setAlbumName(track.getAlbum() != null ? track.getAlbum().getName() : "");
            favorite.setDurationMs(track.getDuration_ms());
            favorite.setPreviewUrl(track.getPreview_url());
            favorite.setSpotifyUrl(track.getExternal_urls() != null ? track.getExternal_urls().getSpotify() : "");
            favorite.setPopularity(track.getPopularity());
            favorite.setExplicit(track.getExplicit());
            favorite.setAddedDate(LocalDateTime.now());
            
            favoriteTrackRepository.save(favorite);
        }
    }
    
    public void removeFromFavorites(String trackId) {
        favoriteTrackRepository.deleteByTrackId(trackId);
    }
    
    public boolean isFavorite(String trackId) {
        return favoriteTrackRepository.existsByTrackId(trackId);
    }
    
    // Playlist Management
    public List<PlaylistDto> getPlaylists() {
        List<Playlist> playlists = playlistRepository.findAllByOrderByCreatedDateDesc();
        return playlists.stream()
            .map(this::convertToPlaylistDto)
            .collect(Collectors.toList());
    }
    
    public PlaylistDto createPlaylist(PlaylistDto playlistDto) {
        Playlist playlist = new Playlist();
        playlist.setId(UUID.randomUUID().toString());
        playlist.setName(playlistDto.getName());
        playlist.setDescription(playlistDto.getDescription());
        playlist.setCreatedDate(LocalDateTime.now());
        playlist.setUpdatedDate(LocalDateTime.now());
        
        Playlist saved = playlistRepository.save(playlist);
        return convertToPlaylistDto(saved);
    }
    
    public PlaylistDto updatePlaylist(String playlistId, PlaylistDto playlistDto) {
        Playlist playlist = playlistRepository.findById(playlistId)
            .orElseThrow(() -> new RuntimeException("Playlist not found"));
        
        playlist.setName(playlistDto.getName());
        playlist.setDescription(playlistDto.getDescription());
        playlist.setUpdatedDate(LocalDateTime.now());
        
        Playlist updated = playlistRepository.save(playlist);
        return convertToPlaylistDto(updated);
    }
    
    public void deletePlaylist(String playlistId) {
        playlistTrackRepository.deleteByPlaylistId(playlistId);
        playlistRepository.deleteById(playlistId);
    }
    
    public void addTrackToPlaylist(String playlistId, TrackDto track) {
        if (!playlistTrackRepository.existsByPlaylistIdAndTrackId(playlistId, track.getId())) {
            // Find the playlist
            Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
            
            PlaylistTrack playlistTrack = new PlaylistTrack();
            playlistTrack.setPlaylist(playlist);
            playlistTrack.setTrackId(track.getId());
            playlistTrack.setTrackName(track.getName());
            playlistTrack.setArtistNames(track.getArtists().stream()
                .map(ArtistDto::getName)
                .collect(Collectors.joining(", ")));
            playlistTrack.setAlbumName(track.getAlbum() != null ? track.getAlbum().getName() : "");
            playlistTrack.setDurationMs(track.getDuration_ms());
            playlistTrack.setPreviewUrl(track.getPreview_url());
            playlistTrack.setAddedDate(LocalDateTime.now());
            
            // Set position as the next position in the playlist
            Integer maxPosition = playlistTrackRepository.findMaxPositionByPlaylistId(playlistId);
            playlistTrack.setPosition(maxPosition != null ? maxPosition + 1 : 1);
            
            playlistTrackRepository.save(playlistTrack);
        }
    }
    
    public void removeTrackFromPlaylist(String playlistId, String trackId) {
        playlistTrackRepository.deleteByPlaylistIdAndTrackId(playlistId, trackId);
    }
    
    // Recommendations
    public List<TrackDto> getRecommendations(String seedTracks, String seedArtists, String seedGenres) {
        try {
            StringBuilder url = new StringBuilder(spotifyApiBaseUrl + "/recommendations?limit=20");
            
            if (seedTracks != null && !seedTracks.isEmpty()) {
                url.append("&seed_tracks=").append(seedTracks);
            }
            if (seedArtists != null && !seedArtists.isEmpty()) {
                url.append("&seed_artists=").append(seedArtists);
            }
            if (seedGenres != null && !seedGenres.isEmpty()) {
                url.append("&seed_genres=").append(seedGenres);
            }
            
            String response = webClient.get()
                .uri(url.toString())
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            JsonNode jsonNode = objectMapper.readTree(response);
            JsonNode tracks = jsonNode.get("tracks");
            
            List<TrackDto> recommendations = new ArrayList<>();
            for (JsonNode track : tracks) {
                recommendations.add(parseTrackFromJson(track));
            }
            
            return recommendations;
            
        } catch (Exception e) {
            System.err.println("Error getting recommendations: " + e.getMessage());
            return createMockRecommendations();
        }
    }
    
    public List<TrackDto> getTopTracks(String timeRange) {
        // Note: This endpoint requires user authentication, so we'll return mock data
        // In a real implementation, you'd need OAuth flow for user-specific data
        return createMockTopTracks();
    }
    
    public List<ArtistDto> getTopArtists(String timeRange) {
        // Note: This endpoint requires user authentication, so we'll return mock data
        return createMockTopArtists();
    }
    
    // Music Collection Overview
    public Map<String, Object> getMusicCollection() {
        Map<String, Object> collection = new HashMap<>();
        
        List<FavoriteTrack> favorites = favoriteTrackRepository.findAllByOrderByAddedDateDesc();
        List<Playlist> playlists = playlistRepository.findAllByOrderByCreatedDateDesc();
        
        collection.put("totalFavorites", favorites.size());
        collection.put("totalPlaylists", playlists.size());
        collection.put("recentFavorites", favorites.stream()
            .limit(5)
            .map(this::convertToTrackDto)
            .collect(Collectors.toList()));
        collection.put("recentPlaylists", playlists.stream()
            .limit(5)
            .map(this::convertToPlaylistDto)
            .collect(Collectors.toList()));
        
        return collection;
    }
    
    // Helper Methods for JSON Parsing
    private SpotifySearchResponseDto parseSpotifySearchResponse(String response) {
        try {
            JsonNode jsonNode = objectMapper.readTree(response);
            SpotifySearchResponseDto searchResponse = new SpotifySearchResponseDto();
            
            // Handle tracks
            if (jsonNode.has("tracks")) {
                JsonNode tracksNode = jsonNode.get("tracks");
                List<TrackDto> tracks = new ArrayList<>();
                
                for (JsonNode track : tracksNode.get("items")) {
                    tracks.add(parseTrackFromJson(track));
                }
                
                SpotifySearchResponseDto.TracksDto tracksDto = new SpotifySearchResponseDto.TracksDto();
                tracksDto.setItems(tracks);
                tracksDto.setTotal(tracksNode.get("total").asInt());
                tracksDto.setLimit(tracksNode.get("limit").asInt());
                tracksDto.setOffset(tracksNode.get("offset").asInt());
                
                searchResponse.setTracks(tracksDto);
            }
            
            // Handle artists
            if (jsonNode.has("artists")) {
                JsonNode artistsNode = jsonNode.get("artists");
                List<ArtistDto> artists = new ArrayList<>();
                
                for (JsonNode artist : artistsNode.get("items")) {
                    artists.add(parseArtistFromJson(artist));
                }
                
                SpotifySearchResponseDto.ArtistsDto artistsDto = new SpotifySearchResponseDto.ArtistsDto();
                artistsDto.setItems(artists);
                artistsDto.setTotal(artistsNode.get("total").asInt());
                artistsDto.setLimit(artistsNode.get("limit").asInt());
                artistsDto.setOffset(artistsNode.get("offset").asInt());
                
                searchResponse.setArtists(artistsDto);
            }
            
            return searchResponse;
            
        } catch (Exception e) {
            System.err.println("Error parsing search response: " + e.getMessage());
            return new SpotifySearchResponseDto();
        }
    }
    
    private TrackDto parseTrackFromJson(JsonNode trackNode) {
        TrackDto track = new TrackDto();
        
        track.setId(trackNode.get("id").asText());
        track.setName(trackNode.get("name").asText());
        track.setDuration_ms(trackNode.get("duration_ms").asLong());
        track.setPopularity(trackNode.get("popularity").asInt());
        track.setExplicit(trackNode.get("explicit").asBoolean());
        
        if (trackNode.has("preview_url") && !trackNode.get("preview_url").isNull()) {
            track.setPreview_url(trackNode.get("preview_url").asText());
        }
        
        // Parse artists
        List<ArtistDto> artists = new ArrayList<>();
        for (JsonNode artist : trackNode.get("artists")) {
            artists.add(parseArtistFromJson(artist));
        }
        track.setArtists(artists);
        
        // Parse album
        if (trackNode.has("album")) {
            track.setAlbum(parseAlbumFromJson(trackNode.get("album")));
        }
        
        // Parse external URLs
        if (trackNode.has("external_urls")) {
            ExternalUrlsDto externalUrls = new ExternalUrlsDto();
            externalUrls.setSpotify(trackNode.get("external_urls").get("spotify").asText());
            track.setExternal_urls(externalUrls);
        }
        
        return track;
    }
    
    private ArtistDto parseArtistFromJson(JsonNode artistNode) {
        ArtistDto artist = new ArtistDto();
        artist.setId(artistNode.get("id").asText());
        artist.setName(artistNode.get("name").asText());
        
        if (artistNode.has("popularity")) {
            artist.setPopularity(artistNode.get("popularity").asInt());
        }
        
        // Parse artist images
        if (artistNode.has("images") && artistNode.get("images").isArray() && artistNode.get("images").size() > 0) {
            List<ImageDto> images = new ArrayList<>();
            for (JsonNode image : artistNode.get("images")) {
                ImageDto imageDto = new ImageDto();
                imageDto.setUrl(image.get("url").asText());
                imageDto.setHeight(image.get("height").asInt());
                imageDto.setWidth(image.get("width").asInt());
                images.add(imageDto);
            }
            artist.setImages(images);
        }
        
        // Parse genres
        if (artistNode.has("genres") && artistNode.get("genres").isArray()) {
            List<String> genres = new ArrayList<>();
            for (JsonNode genre : artistNode.get("genres")) {
                genres.add(genre.asText());
            }
            artist.setGenres(genres);
        }
        
        if (artistNode.has("external_urls")) {
            ExternalUrlsDto externalUrls = new ExternalUrlsDto();
            externalUrls.setSpotify(artistNode.get("external_urls").get("spotify").asText());
            artist.setExternal_urls(externalUrls);
        }
        
        return artist;
    }
    
    private AlbumDto parseAlbumFromJson(JsonNode albumNode) {
        AlbumDto album = new AlbumDto();
        album.setId(albumNode.get("id").asText());
        album.setName(albumNode.get("name").asText());
        
        if (albumNode.has("release_date")) {
            album.setRelease_date(albumNode.get("release_date").asText());
        }
        
        if (albumNode.has("images") && albumNode.get("images").isArray() && albumNode.get("images").size() > 0) {
            List<ImageDto> images = new ArrayList<>();
            for (JsonNode image : albumNode.get("images")) {
                ImageDto imageDto = new ImageDto();
                imageDto.setUrl(image.get("url").asText());
                imageDto.setHeight(image.get("height").asInt());
                imageDto.setWidth(image.get("width").asInt());
                images.add(imageDto);
            }
            album.setImages(images);
        }
        
        if (albumNode.has("external_urls")) {
            ExternalUrlsDto externalUrls = new ExternalUrlsDto();
            externalUrls.setSpotify(albumNode.get("external_urls").get("spotify").asText());
            album.setExternal_urls(externalUrls);
        }
        
        return album;
    }
    
    // Conversion Methods
    private TrackDto convertToTrackDto(FavoriteTrack favorite) {
        TrackDto track = new TrackDto();
        track.setId(favorite.getTrackId());
        track.setName(favorite.getTrackName());
        track.setDuration_ms(favorite.getDurationMs());
        track.setPreview_url(favorite.getPreviewUrl());
        track.setPopularity(favorite.getPopularity());
        track.setExplicit(favorite.getExplicit());
        track.setIs_favorite(true);
        track.setAdded_date(favorite.getAddedDate());
        
        // Create basic artist and album info from stored strings
        List<ArtistDto> artists = Arrays.stream(favorite.getArtistNames().split(", "))
            .map(name -> {
                ArtistDto artist = new ArtistDto();
                artist.setName(name);
                return artist;
            })
            .collect(Collectors.toList());
        track.setArtists(artists);
        
        if (favorite.getAlbumName() != null && !favorite.getAlbumName().isEmpty()) {
            AlbumDto album = new AlbumDto();
            album.setName(favorite.getAlbumName());
            track.setAlbum(album);
        }
        
        if (favorite.getSpotifyUrl() != null) {
            ExternalUrlsDto externalUrls = new ExternalUrlsDto();
            externalUrls.setSpotify(favorite.getSpotifyUrl());
            track.setExternal_urls(externalUrls);
        }
        
        return track;
    }
    
    private PlaylistDto convertToPlaylistDto(Playlist playlist) {
        PlaylistDto dto = new PlaylistDto();
        dto.setId(playlist.getId());
        dto.setName(playlist.getName());
        dto.setDescription(playlist.getDescription());
        dto.setCreated_date(playlist.getCreatedDate());
        dto.setUpdated_date(playlist.getUpdatedDate());
        
        // Get tracks for this playlist
        List<PlaylistTrack> playlistTracks = playlistTrackRepository.findByPlaylistIdOrderByAddedDateDesc(playlist.getId());
        List<TrackDto> tracks = playlistTracks.stream()
            .map(this::convertPlaylistTrackToTrackDto)
            .collect(Collectors.toList());
        dto.setTracks(tracks);
        
        return dto;
    }
    
    private TrackDto convertPlaylistTrackToTrackDto(PlaylistTrack playlistTrack) {
        TrackDto track = new TrackDto();
        track.setId(playlistTrack.getTrackId());
        track.setName(playlistTrack.getTrackName());
        track.setDuration_ms(playlistTrack.getDurationMs());
        track.setPreview_url(playlistTrack.getPreviewUrl());
        track.setAdded_date(playlistTrack.getAddedDate());
        
        // Create basic artist and album info
        List<ArtistDto> artists = Arrays.stream(playlistTrack.getArtistNames().split(", "))
            .map(name -> {
                ArtistDto artist = new ArtistDto();
                artist.setName(name);
                return artist;
            })
            .collect(Collectors.toList());
        track.setArtists(artists);
        
        if (playlistTrack.getAlbumName() != null && !playlistTrack.getAlbumName().isEmpty()) {
            AlbumDto album = new AlbumDto();
            album.setName(playlistTrack.getAlbumName());
            track.setAlbum(album);
        }
        
        return track;
    }
    
    // Mock Data Methods (for development without Spotify API)
    private SpotifySearchResponseDto createMockSearchResponse(String query) {
        SpotifySearchResponseDto response = new SpotifySearchResponseDto();
        List<TrackDto> tracks = new ArrayList<>();
        
        // Create some mock tracks based on the search query
        for (int i = 1; i <= 5; i++) {
            tracks.add(createMockTrack("mock_track_" + i + "_" + query.replaceAll(" ", "_")));
        }
        
        SpotifySearchResponseDto.TracksDto tracksDto = new SpotifySearchResponseDto.TracksDto();
        tracksDto.setItems(tracks);
        tracksDto.setTotal(tracks.size());
        tracksDto.setLimit(20);
        tracksDto.setOffset(0);
        
        response.setTracks(tracksDto);
        return response;
    }
    
    private TrackDto createMockTrack(String trackId) {
        TrackDto track = new TrackDto();
        track.setId(trackId);
        track.setName("Mock Track - " + trackId);
        track.setDuration_ms(180000L); // 3 minutes
        track.setPopularity(75);
        track.setExplicit(false);
        track.setPreview_url("https://example.com/preview/" + trackId);
        
        // Mock artist
        ArtistDto artist = new ArtistDto();
        artist.setId("mock_artist_" + trackId);
        artist.setName("Mock Artist");
        track.setArtists(Arrays.asList(artist));
        
        // Mock album
        AlbumDto album = new AlbumDto();
        album.setId("mock_album_" + trackId);
        album.setName("Mock Album");
        album.setRelease_date("2023-01-01");
        track.setAlbum(album);
        
        // Mock external URLs
        ExternalUrlsDto externalUrls = new ExternalUrlsDto();
        externalUrls.setSpotify("https://open.spotify.com/track/" + trackId);
        track.setExternal_urls(externalUrls);
        
        return track;
    }
    
    private ArtistDto createMockArtist(String artistId) {
        ArtistDto artist = new ArtistDto();
        artist.setId(artistId);
        artist.setName("Mock Artist - " + artistId);
        artist.setPopularity(80);
        
        ExternalUrlsDto externalUrls = new ExternalUrlsDto();
        externalUrls.setSpotify("https://open.spotify.com/artist/" + artistId);
        artist.setExternal_urls(externalUrls);
        
        return artist;
    }
    
    private AlbumDto createMockAlbum(String albumId) {
        AlbumDto album = new AlbumDto();
        album.setId(albumId);
        album.setName("Mock Album - " + albumId);
        album.setRelease_date("2023-01-01");
        
        ExternalUrlsDto externalUrls = new ExternalUrlsDto();
        externalUrls.setSpotify("https://open.spotify.com/album/" + albumId);
        album.setExternal_urls(externalUrls);
        
        return album;
    }
    
    private List<TrackDto> createMockRecommendations() {
        List<TrackDto> recommendations = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            recommendations.add(createMockTrack("recommendation_" + i));
        }
        return recommendations;
    }
    
    private List<TrackDto> createMockTopTracks() {
        List<TrackDto> topTracks = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            topTracks.add(createMockTrack("top_track_" + i));
        }
        return topTracks;
    }
    
    private List<ArtistDto> createMockTopArtists() {
        List<ArtistDto> topArtists = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            topArtists.add(createMockArtist("top_artist_" + i));
        }
        return topArtists;
    }

    // Add these methods to MusicService

    public List<TrackDto> getGlobalTopTracks(Integer limit) {
        try {
            // Search for popular songs across different genres to simulate "top tracks"
            List<String> popularQueries = Arrays.asList("popular songs 2024", "top hits", "trending music", "chart toppers");
            List<TrackDto> allTracks = new ArrayList<>();
            
            for (String query : popularQueries) {
                SpotifySearchResponseDto searchResult = searchTracks(query, "track", 5, 0);
                if (searchResult.getTracks() != null && searchResult.getTracks().getItems() != null) {
                    allTracks.addAll(searchResult.getTracks().getItems());
                }
            }
            
            // Return unique tracks, limited by the requested limit
            return allTracks.stream()
                .distinct()
                .limit(limit)
                .collect(Collectors.toList());
            
        } catch (Exception e) {
            logger.error("Error fetching global top tracks: {}", e.getMessage());
            return createMockTopTracks();
        }
    }

    public List<ArtistDto> getGlobalTopArtists(Integer limit) {
        try {
            // Search for popular artists across different genres and popular names
            List<String> popularArtists = Arrays.asList("adele", "taylor swift", "drake", "billie eilish", "ed sheeran", "ariana grande");
            List<ArtistDto> allArtists = new ArrayList<>();
            
            for (String artistName : popularArtists) {
                SpotifySearchResponseDto searchResult = searchTracks(artistName, "artist", 3, 0);
                if (searchResult.getArtists() != null && searchResult.getArtists().getItems() != null) {
                    allArtists.addAll(searchResult.getArtists().getItems());
                }
            }
            
            // Remove duplicates and limit results
            return allArtists.stream()
                .distinct()
                .limit(limit)
                .collect(Collectors.toList());
                
        } catch (Exception e) {
            logger.error("Error fetching global top artists: {}", e.getMessage());
            return createMockTopArtists();
        }
    }

    public List<AlbumDto> getNewReleases(Integer limit) {
        try {
            String url = spotifyApiBaseUrl + "/browse/new-releases?limit=" + limit;
            
            WebClient.ResponseSpec responseSpec = spotifyWebClient
                .get()
                .uri(url)
                .header("Authorization", "Bearer " + getAccessToken())
                .retrieve();
                
            // Parse new releases response
            return createMockNewReleases(); // Fallback for now
            
        } catch (Exception e) {
            logger.error("Error fetching new releases: {}", e.getMessage());
            return createMockNewReleases();
        }
    }

    // Add the missing createMockNewReleases method
    private List<AlbumDto> createMockNewReleases() {
        List<AlbumDto> newReleases = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            newReleases.add(createMockAlbum("new_release_" + i));
        }
        return newReleases;
    }


}
