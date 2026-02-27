package com.TechforProgram.ReactSpringBootBackend.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/callback")
public class SpotifyCallbackController {
    
    @Value("${spotify.redirect.uri}")
    private String redirectUri;
    
    /**
     * Spotify OAuth callback endpoint
     * This endpoint will be called by Spotify after user authorization
     */
    @GetMapping
    public Map<String, Object> spotifyCallback(
            @RequestParam(value = "code", required = false) String code,
            @RequestParam(value = "state", required = false) String state,
            @RequestParam(value = "error", required = false) String error) {
        
        Map<String, Object> response = new HashMap<>();
        
        if (error != null) {
            response.put("success", false);
            response.put("error", error);
            response.put("message", "Spotify authorization failed: " + error);
            return response;
        }
        
        if (code != null) {
            response.put("success", true);
            response.put("code", code);
            response.put("state", state);
            response.put("message", "Authorization successful! You can close this window.");
            
            // TODO: Exchange authorization code for access token
            // This will be implemented when OAuth flow is needed for user-specific features
            
            return response;
        }
        
        response.put("success", false);
        response.put("message", "Invalid callback - no code or error received");
        return response;
    }
    
    /**
     * Get the configured redirect URI for frontend reference
     */
    @GetMapping("/uri")
    public Map<String, String> getRedirectUri() {
        Map<String, String> response = new HashMap<>();
        response.put("redirectUri", redirectUri);
        return response;
    }
}
