package com.TechforProgram.ReactSpringBootBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TechforProgram.ReactSpringBootBackend.model.Video;

public interface VideoRepository extends JpaRepository<Video,String> {
    
}
