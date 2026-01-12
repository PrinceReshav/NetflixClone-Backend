package com.pm.netflixclone.service;


import com.pm.netflixclone.dto.request.VideoRequest;
import com.pm.netflixclone.dto.response.MessageResponse;
import com.pm.netflixclone.dto.response.PageResponse;
import com.pm.netflixclone.dto.response.VideoResponse;
import com.pm.netflixclone.dto.response.VideoStatsResponse;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.util.List;


public interface VideoService {


    MessageResponse createVideoByAdmin( VideoRequest videoRequest);

    PageResponse<VideoResponse> getAllAdminVideos(int page, int size, String search);

    MessageResponse updateVideoByAdmin(Long id, @Valid VideoRequest videoRequest);

    MessageResponse deleteVideoByAdmin(Long id);

    MessageResponse toggleVideoPublishStatusByAdmin(Long id, boolean value);

    VideoStatsResponse getAdminStats();

    PageResponse<VideoResponse> getPublishedVideos(int page, int size, String search, String email);

    List<VideoResponse> getFeaturedVideos();
}
