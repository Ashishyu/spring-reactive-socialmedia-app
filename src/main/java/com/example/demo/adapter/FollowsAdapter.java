package com.example.demo.adapter;

import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.models.Follows;

import java.time.LocalDateTime;

public class FollowsAdapter {
    public static FollowResponseDTO toFollowResponseDTO(Follows follow) {
        return FollowResponseDTO.builder()
                .followerId(follow.getFollowerId())
                .targetId(follow.getTargetId())
                .targetType(follow.getTargetType())
                .createdAt(follow.getCreatedAt())
                .build();

    }

    public static Follows toFollow(String followerId, String targetId, String targetType) {
        return Follows.builder()
                .followerId(followerId)
                .targetId(targetId)
                .targetType(targetType)
                .createdAt(LocalDateTime.now())
                .build();
    }

}
