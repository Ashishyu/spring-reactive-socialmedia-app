package com.example.demo.adapter;

import com.example.demo.dto.TagResponseDTO;
import com.example.demo.models.Tags;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class TagsAdapter {
    public static Tags toTag(String tagName, String tagDescription, String createdBy) {
        return Tags.builder()
                .tagName(tagName)
                .tagDescription(tagDescription)
                .createdAt(LocalDateTime.now())
                .createdBy(createdBy)
                .build();
    }

    public static TagResponseDTO tagResponseDTO (Tags tag) {
        return TagResponseDTO.builder()
                .tagName(tag.getTagName())
                .tagDescription(tag.getTagDescription())
                .tagId(tag.getTagId())
                .createdBy(tag.getCreatedBy())
                .createdAt(tag.getCreatedAt())
                .build();
    }

}
