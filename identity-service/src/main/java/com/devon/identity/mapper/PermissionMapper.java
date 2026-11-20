package com.devon.identity.mapper;

import com.devon.identity.dto.request.PermissionRequest;
import com.devon.identity.dto.response.PermissionResponse;
import com.devon.identity.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
