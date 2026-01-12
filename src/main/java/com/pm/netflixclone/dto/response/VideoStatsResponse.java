package com.pm.netflixclone.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoStatsResponse {
    private long totalVideos;
    private long publishedVideos;
    private long totalDuration;
}
