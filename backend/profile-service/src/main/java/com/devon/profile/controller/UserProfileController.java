package com.devon.profile.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.devon.profile.dto.request.ProfileCreateRequest;
import com.devon.profile.dto.response.ApiResponse;
import com.devon.profile.dto.response.UserProfileReponse;
import com.devon.profile.service.UserProfileSevice;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class UserProfileController {

    private final UserProfileSevice userProfileSevice;

    // Create profile user
    @PostMapping("/users")
    public ApiResponse<UserProfileReponse> createProfile(@RequestBody ProfileCreateRequest profileCreateRequest) {
        return ApiResponse.<UserProfileReponse>builder()
                .message("Create profile successfuly")
                .result(userProfileSevice.createProfile(profileCreateRequest))
                .build();
    }


    // Seacrch user by Id
    @GetMapping("/users/{userId}")
    public ApiResponse<UserProfileReponse> getAllProfile(@PathVariable String userId) {
        return ApiResponse.<UserProfileReponse>builder()
                .message("Create profile successfuly")
                .result(userProfileSevice.getUserProfileByUserId(userId))
                .build();
    }    // Search user all
    @GetMapping("/users")
    public ApiResponse<List<UserProfileReponse>> getAllProfile() {
        return ApiResponse.<List<UserProfileReponse>>builder()
                .message("Create profile successfuly")
                .result(userProfileSevice.getAllProfile())
                .build();
    }

    @DeleteMapping("/users/{userId}")
    public ApiResponse<String> deleteProfile(@PathVariable String userId) {
        userProfileSevice.deleteProfileByUserId(userId);
        return ApiResponse.<String>builder()
                .message("Delete profile successfully")
                .result("Profile has been deleted")
                .build();
    }
}
