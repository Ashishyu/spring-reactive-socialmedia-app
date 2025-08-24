package com.example.demo.services;

import com.example.demo.dto.FollowRequestDTO;
import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.dto.ResponseDTO;
import com.example.demo.models.Follows;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IFollowService {

    Mono<FollowResponseDTO> createFollow(String followerId, String targetId, String targetType);
    Mono<Follows> removeFollow(String followerId, String targetId);

}
