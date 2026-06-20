package com.minhthuan.blogplatform.domain.auth.mapper;

import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface AuthMapper {
    User toUser(RegisterRequest registerRequest);
    @Mapping(source = "id", target = "userId")
    RegisterResponse toRegisterResponse(User user);
}
