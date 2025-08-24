package com.example.demo.services;

import com.example.demo.adapter.TagsAdapter;
import com.example.demo.dto.TagResponseDTO;
import com.example.demo.exception.ErrorResponse;
import com.example.demo.models.Tags;
import com.example.demo.repositories.ITagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TagService implements ITagService{

    private final ITagRepository tagRepository;

    @Override
    public Mono<Boolean> isValidTag(String tagName) {
        return tagRepository.existsByTagName(tagName);
    }

    @Override
    public Mono<TagResponseDTO> createTag(String tagName, String tagDescription, String createdBy) {

//        if (!isValidTag(tagName))
//            throw new ErrorResponse(409, "Tag: " + tagName + " already exists", LocalDateTime.now());

        Tags tag = TagsAdapter.toTag(tagName, tagDescription, createdBy);

        return tagRepository.save(tag)
                .map(TagsAdapter::tagResponseDTO)
                .doOnSuccess(response -> System.out.println("Tag created successfully!" + response))
                .doOnError(response -> System.out.println("Error creating Tag!" + response));

    }

    @Override
    public Flux<TagResponseDTO> getAllTags() {
        return tagRepository.findAll()
                .map(TagsAdapter::tagResponseDTO)
                .doOnComplete(() -> System.out.println("Tag created successfully!"))
                .doOnError(response -> System.out.println("Error creating Tag!" + response));
    }

    @Override
    public Mono<TagResponseDTO> getTag(String topicName) {
        return tagRepository.findByTagName(topicName)
                .map(TagsAdapter::tagResponseDTO)
                .doOnSuccess(response -> System.out.println("Tag created successfully!" + response))
                .doOnError(response -> System.out.println("Error creating Tag!" + response));
    }

}
