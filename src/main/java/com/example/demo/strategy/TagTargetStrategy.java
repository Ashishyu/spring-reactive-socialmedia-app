package com.example.demo.strategy;

import com.example.demo.exception.NotFoundException;
import com.example.demo.models.Tags;
import com.example.demo.repositories.ITagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class TagTargetStrategy implements ITargetFetchStrategy{

    private final ITagRepository tagRepository;

    @Override
    public Mono<String> fetchTargetId(String targetName) {
        return tagRepository.findByTagName(targetName)
                .switchIfEmpty(Mono.error(new NotFoundException("Target tag not found")))
                .map(Tags::getTagId);
    }

    @Override
    public boolean supports(String targetType) {
        return "tag".equalsIgnoreCase(targetType);
    }
}
