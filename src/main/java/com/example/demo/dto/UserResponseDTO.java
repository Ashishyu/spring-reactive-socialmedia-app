package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {
    private String id;
    private String userName;
    private String fullName;
    private String email;
    private int followerCount;
    private int followingCount;
    private LocalDateTime createdAt;
}
