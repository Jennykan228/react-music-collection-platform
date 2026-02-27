package com.TechforProgram.ReactSpringBootBackend.repository;

import com.TechforProgram.ReactSpringBootBackend.model.FavoriteTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteTrackRepository extends JpaRepository<FavoriteTrack, Long> {
    
    Optional<FavoriteTrack> findByTrackId(String trackId);
    
    boolean existsByTrackId(String trackId);
    
    void deleteByTrackId(String trackId);
    
    List<FavoriteTrack> findAllByOrderByAddedDateDesc();
    
    @Query("SELECT COUNT(f) FROM FavoriteTrack f")
    Long countTotalFavorites();
    
    @Query("SELECT f FROM FavoriteTrack f WHERE f.trackName LIKE %:searchTerm% OR f.artistNames LIKE %:searchTerm% OR f.albumName LIKE %:searchTerm%")
    List<FavoriteTrack> findBySearchTerm(@Param("searchTerm") String searchTerm);
    
    // For future user management
    List<FavoriteTrack> findByUserIdOrderByAddedDateDesc(String userId);
}
