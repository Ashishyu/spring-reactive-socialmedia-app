package com.example.demo.controllers;

import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.services.IFollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/follow")
public class FollowController {
    private final IFollowService followService;

    @PostMapping("/follow")
    public Mono<FollowResponseDTO> createFollow(@RequestParam String followerId,
                                                @RequestParam String targetId,
                                                @RequestParam String targetType) {
        return followService.createFollow(followerId, targetId, targetType);
    }

}
