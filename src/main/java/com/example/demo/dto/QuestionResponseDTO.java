package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionResponseDTO {

    private String id;
    private String title;
    private String content;
    private LocalDateTime createdAt;

}
