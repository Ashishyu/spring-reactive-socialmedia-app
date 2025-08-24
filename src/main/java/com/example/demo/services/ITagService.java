package com.example.demo.services;

import com.example.demo.dto.TagResponseDTO;
import com.example.demo.models.Tags;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ITagService {
    Mono<Boolean> isValidTag(String tagName);

    Mono<TagResponseDTO> createTag(String tagName, String tagDescription, String createdBy);

    Flux<TagResponseDTO> getAllTags();

    Mono<TagResponseDTO> getTag(String topicName);
}
