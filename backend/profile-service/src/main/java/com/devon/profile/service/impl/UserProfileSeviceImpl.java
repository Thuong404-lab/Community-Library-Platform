package com.devon.profile.service.impl;

import com.devon.profile.dto.request.ProfileCreateRequest;
import com.devon.profile.dto.response.UserProfileReponse;
import com.devon.profile.entity.UserProfile;
import com.devon.profile.mapper.UserProfileMapper;
import com.devon.profile.repository.UserProfileRepository;
import com.devon.profile.service.UserProfileSevice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProfileSeviceImpl implements UserProfileSevice {

    private final UserProfileMapper userProfileMapper;
    private final UserProfileRepository userProfileRepository;

    @Override
    public UserProfileReponse createProfile(ProfileCreateRequest profileCreateRequest) {

        UserProfile userProfile = userProfileMapper.toUserProfile(profileCreateRequest);
        userProfile = userProfileRepository.save(userProfile);

        return userProfileMapper.toUserProfileReponse((userProfile));
    }

    @Override
    public List<UserProfileReponse> getAllProfile() {
        List<UserProfile> userProfiles = userProfileRepository.findAll();
        return userProfiles.stream()
                .map(userProfileMapper::toUserProfileReponse)
                .toList();
    }

    @Override
    public UserProfileReponse getUserProfileByUserId(String userId) {
        UserProfile userProfile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        return userProfileMapper.toUserProfileReponse(userProfile);
    }

    @Override
    public void deleteProfileByUserId(String userId) {
       userProfileRepository.findByUserId(userId)
                .ifPresent(userProfileRepository::delete);
    }
}
