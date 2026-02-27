package com.TechforProgram.ReactSpringBootBackend.repository;

import com.TechforProgram.ReactSpringBootBackend.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, String> {
    
    List<Playlist> findAllByOrderByCreatedDateDesc();
    
    List<Playlist> findByIsPublicTrueOrderByCreatedDateDesc();
    
    @Query("SELECT p FROM Playlist p WHERE p.name LIKE %:searchTerm% OR p.description LIKE %:searchTerm%")
    List<Playlist> findBySearchTerm(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT COUNT(p) FROM Playlist p")
    Long countTotalPlaylists();
    
    // For future user management
    List<Playlist> findByUserIdOrderByCreatedDateDesc(String userId);
    
    List<Playlist> findByUserIdAndIsPublicTrueOrderByCreatedDateDesc(String userId);
}
