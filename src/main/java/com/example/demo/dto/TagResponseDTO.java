package com.example.demo.dto;

import com.example.demo.models.Tags;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TagResponseDTO {
    private String tagId;
    private String tagName;
    private String tagDescription;
    private String createdBy;

    private LocalDateTime createdAt;
}
