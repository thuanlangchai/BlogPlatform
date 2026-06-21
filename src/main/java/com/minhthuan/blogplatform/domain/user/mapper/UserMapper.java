package com.minhthuan.blogplatform.domain.user.mapper;

import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", expression = "java(user.getUserRoles().stream()" +
            ".map(ur -> ur.getRoles().getName()).toList())")
    @Mapping(target = "avatarUrl", expression = "java(user.getAvatar() != null ? user.getAvatar().getUrl() : null)")
    @Mapping(target = "status", expression = "java(user.getStatus().name())")
    UserResponse toUserResponse(User user);
    void updateUserFromDto(UserUpdateRequest userUpdateRequest, @MappingTarget User user);
    PublicUserResponse toPublicUserResponse(User user);
}
