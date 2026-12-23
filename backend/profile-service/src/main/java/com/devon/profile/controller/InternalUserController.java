package com.devon.profile.controller;

import com.devon.profile.dto.request.ProfileCreateRequest;
import com.devon.profile.dto.response.ApiResponse;
import com.devon.profile.dto.response.UserProfileReponse;
import com.devon.profile.service.UserProfileSevice;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class InternalUserController {

    final UserProfileSevice userProfileSevice;

    // Create profile user
    @PostMapping("/internal/users")
    public ApiResponse<UserProfileReponse> createProfile(@RequestBody ProfileCreateRequest profileCreateRequest) {
        return ApiResponse.<UserProfileReponse>builder()
                .message("Create profile successfuly")
                .result(userProfileSevice.createProfile(profileCreateRequest))
                .build();
    }

    // Delete profile user
    @DeleteMapping("/internal/users/{userId}")
    public ApiResponse<String> deleteProfile(@PathVariable String userId) {
        userProfileSevice.deleteProfileByUserId(userId);
        return ApiResponse.<String>builder()
                .message("Delete profile successfully")
                .result("Profile has been deleted")
                .build();
    }

}
