package com.TechforProgram.ReactSpringBootBackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class uploadVideoResponse {
    private String videoId;
    private String videoUrl;
    
}
