package com.minhthuan.blogplatform.domain.user.mapper;

import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", expression = "java(user.getUserRoles().stream()" +
            ".map(ur -> ur.getRoles().getName()).toList())")
    UserResponse toUserResponse(User user);
}
