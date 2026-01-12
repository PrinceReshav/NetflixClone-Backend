package com.pm.netflixclone.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;

// As its a response we dont need setters
@Getter
@AllArgsConstructor
public class EmailValidationResponse {
    private boolean exists;
    private boolean available;
}
