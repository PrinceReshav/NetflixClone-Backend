package com.pm.netflixclone.service;

import com.pm.netflixclone.dto.request.UserRequest;
import com.pm.netflixclone.dto.response.MessageResponse;
import com.pm.netflixclone.dto.response.PageResponse;
import com.pm.netflixclone.dto.response.UserResponse;
import org.jspecify.annotations.Nullable;

public interface UserService {
     MessageResponse createUser(UserRequest userRequest);

     MessageResponse updateUser(Long id, UserRequest userRequest);


     PageResponse<UserResponse> getUsers(int page, int size, String search);

     MessageResponse deleteUser(Long id, String currentUserEmail);

     MessageResponse toggleUserStatus(Long id, String currentUserEmail);

     MessageResponse changeUserRole(Long id, UserRequest userRequest);
}
