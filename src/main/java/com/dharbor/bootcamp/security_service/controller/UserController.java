package com.dharbor.bootcamp.security_service.controller;

import com.dharbor.bootcamp.security_service.clients.UserControllerClient;
import com.dharbor.bootcamp.security_service.dto.entity.User;
import com.dharbor.bootcamp.security_service.dto.request.UserCreateRequest;
import com.dharbor.bootcamp.security_service.dto.response.UserResponse;
import com.dharbor.bootcamp.security_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequiredArgsConstructor
public class UserController implements UserControllerClient {

    private final UserService userService;

    @Override
    @GetMapping("")
    public ResponseEntity<String> getUserTest(){
        return ResponseEntity.ok("Hello World");
    }

    @Override
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(UserCreateRequest userRequest) {
        final UserResponse user = userService.createUser(userRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @Override
    @GetMapping("/fetch/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(userService.getUserById(id));
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadFile(@RequestPart("file") MultipartFile file) {

        String originalFilename = file.getOriginalFilename();

        userService.store(file);

        return ResponseEntity.status(HttpStatus.CREATED).body("File".concat(originalFilename).concat("successfully uploaded"));

    }

}
