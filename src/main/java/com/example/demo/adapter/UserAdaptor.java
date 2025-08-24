package com.example.demo.adapter;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.models.Users;

import java.time.LocalDateTime;

public class UserAdaptor {
    public static Users toUser(UserRequestDTO userRequestDTO) {
        return Users.builder()
                .userName(userRequestDTO.getUserName())
                .password(userRequestDTO.getPassword())
                .fullName(userRequestDTO.getFullName())
                .email(userRequestDTO.getEmail())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static UserResponseDTO toUserResponseDTO(Users user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .followerCount(user.getFollowerCount())
                .followingCount(user.getFollowingCount())
                .createdAt(user.getCreatedAt())
                .build();
    }

}
