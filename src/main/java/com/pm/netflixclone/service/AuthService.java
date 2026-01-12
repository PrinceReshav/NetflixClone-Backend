package com.pm.netflixclone.service;

import com.pm.netflixclone.dto.request.UserRequest;
import com.pm.netflixclone.dto.response.EmailValidationResponse;
import com.pm.netflixclone.dto.response.LoginResponse;
import com.pm.netflixclone.dto.response.MessageResponse;
import com.pm.netflixclone.dto.response.UserResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

public interface AuthService {
    MessageResponse signup(@Valid UserRequest userRequest);
    LoginResponse login( String email,String password);

    @Nullable EmailValidationResponse validateEmail(String email);

    @Nullable MessageResponse verifyEmail(String token);

    @Nullable MessageResponse resendVerification(String email);

    @Nullable MessageResponse forgotPassword(String email);

    @Nullable MessageResponse resetPassword( String token, String newPassword);

    @Nullable MessageResponse changePassword(String email,  String currentPassword, String newPassword);

    @Nullable LoginResponse currentUser(String email);
}
