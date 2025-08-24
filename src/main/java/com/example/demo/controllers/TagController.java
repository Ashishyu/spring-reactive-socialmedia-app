package com.example.demo.controllers;

import com.example.demo.dto.TagResponseDTO;
import com.example.demo.models.Tags;
import com.example.demo.services.ITagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tag")
public class TagController {
    private final ITagService tagService;

    @PostMapping("/create")
    public Mono<TagResponseDTO> createTag(@RequestParam String tagName,
                                          @RequestParam String tagDescription,
                                          @RequestParam String createdBy) {
        return tagService.createTag(tagName, tagDescription, createdBy);
    }

}
