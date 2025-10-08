package com.dharbor.bootcamp.security_service.service;

import com.dharbor.bootcamp.security_service.dto.entity.User;
import com.dharbor.bootcamp.security_service.dto.request.UserCreateRequest;
import com.dharbor.bootcamp.security_service.dto.response.UserResponse;
import com.dharbor.bootcamp.security_service.mapper.UserMapper;
import com.dharbor.bootcamp.security_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public UserResponse createUser(UserCreateRequest userRequest) {
        final User user = userMapper.fromUserCreate(userRequest);

        User createdUser = userRepository.save(user);

        return userMapper.toUserResponse(createdUser);
    }

    public UserResponse getUserById(@PathVariable Long id) {
        return userMapper.toUserResponse(userRepository.findById(id));
    }

    public void store(MultipartFile file) {

    }
}
