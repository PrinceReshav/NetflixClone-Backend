package com.pm.netflixclone.util;

import com.pm.netflixclone.dao.UserRepository;
import com.pm.netflixclone.dao.VideoRepository;
import com.pm.netflixclone.entity.User;
import com.pm.netflixclone.entity.Video;
import com.pm.netflixclone.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

@Component // Object Or Bean of this will be created and managed by the IOC Container and will be injected on Autowired
public class ServiceUtils {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VideoRepository videoRepository;

    public User getUserByEmailOrThrow(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    public User getUserByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public Video getVideoByIdOrThrow(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
    }
}