package com.devon.profile.service;

import java.util.List;

import com.devon.profile.dto.request.ProfileCreateRequest;
import com.devon.profile.dto.response.UserProfileReponse;

public interface UserProfileSevice {
    UserProfileReponse createProfile(ProfileCreateRequest profileCreateRequest);

    List<UserProfileReponse> getAllProfile();

    UserProfileReponse getUserProfileByUserId(String userId);

    void deleteProfileByUserId(String userId);
}
