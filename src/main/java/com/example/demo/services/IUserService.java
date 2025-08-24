package com.example.demo.services;

import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.dto.ResponseDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IUserService {
    Mono<UserResponseDTO> createUser(UserRequestDTO userRequestDTO);
    Mono<UserResponseDTO> getUserById(String userId);
    Mono<Boolean> existsByUsername(String userName);
}
