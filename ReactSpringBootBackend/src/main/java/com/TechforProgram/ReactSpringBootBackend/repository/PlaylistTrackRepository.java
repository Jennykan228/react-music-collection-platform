package com.TechforProgram.ReactSpringBootBackend.repository;

import com.TechforProgram.ReactSpringBootBackend.model.PlaylistTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlaylistTrackRepository extends JpaRepository<PlaylistTrack, Long> {
    
    List<PlaylistTrack> findByPlaylistIdOrderByPosition(String playlistId);
    
    Optional<PlaylistTrack> findByPlaylistIdAndTrackId(String playlistId, String trackId);
    
    void deleteByPlaylistIdAndTrackId(String playlistId, String trackId);
    
    void deleteByPlaylistId(String playlistId);
    
    List<PlaylistTrack> findByPlaylistIdOrderByAddedDateDesc(String playlistId);
    
    @Query("SELECT COUNT(pt) FROM PlaylistTrack pt WHERE pt.playlist.id = :playlistId")
    Long countTracksByPlaylistId(@Param("playlistId") String playlistId);
    
    @Query("SELECT MAX(pt.position) FROM PlaylistTrack pt WHERE pt.playlist.id = :playlistId")
    Integer findMaxPositionByPlaylistId(@Param("playlistId") String playlistId);
    
    boolean existsByPlaylistIdAndTrackId(String playlistId, String trackId);
}
