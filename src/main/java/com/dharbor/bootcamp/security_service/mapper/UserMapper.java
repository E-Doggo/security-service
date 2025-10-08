package com.dharbor.bootcamp.security_service.mapper;

import com.dharbor.bootcamp.security_service.dto.entity.User;
import com.dharbor.bootcamp.security_service.dto.request.UserCreateRequest;
import com.dharbor.bootcamp.security_service.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toUserResponse(User user);

    User fromUserCreate(UserCreateRequest user);
}