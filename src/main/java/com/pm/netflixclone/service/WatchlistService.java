package com.pm.netflixclone.service;

import com.pm.netflixclone.dto.response.MessageResponse;
import com.pm.netflixclone.dto.response.PageResponse;
import com.pm.netflixclone.dto.response.VideoResponse;
import org.jspecify.annotations.Nullable;

public interface WatchlistService {
    MessageResponse addToWatchlist(String email, Long videoId);

    MessageResponse removeFromWatchlist(String email, Long videoId);

    PageResponse<VideoResponse> getWatchlistPaginated(String email, int page, int size, String search);
}
