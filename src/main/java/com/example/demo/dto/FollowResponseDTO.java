package com.example.demo.dto;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FollowResponseDTO {
    private String followerId; // id of who is following (userid)

    private String targetId; // id of what / who is being followed

    private String targetType; // Type - what is being followed, like a topic or a person or ...

    @CreatedDate
    private LocalDateTime createdAt;
}
