package com.dharbor.bootcamp.security_service.clients;

import com.dharbor.bootcamp.security_service.dto.entity.User;
import com.dharbor.bootcamp.security_service.dto.request.UserCreateRequest;
import com.dharbor.bootcamp.security_service.dto.response.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "security-service")
public interface UserControllerClient {

    ResponseEntity<String> getUserTest();

    ResponseEntity<UserResponse> createUser(@RequestBody UserCreateRequest userRequest);

    ResponseEntity<UserResponse> getUserById(@PathVariable Long id);

    ResponseEntity<String> uploadFile(MultipartFile file);
}
