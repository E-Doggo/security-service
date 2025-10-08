package com.dharbor.bootcamp.security_service.repository;

import com.dharbor.bootcamp.security_service.dto.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,String> {

    User findById(Long id);
}
