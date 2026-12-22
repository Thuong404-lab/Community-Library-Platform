package com.devon.identity.mapper;


import com.devon.identity.dto.request.ProfileCreateRequest;
import com.devon.identity.dto.request.UserCreationRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreateRequest toProfileCreateRequest(UserCreationRequest userCreationRequest);
}
