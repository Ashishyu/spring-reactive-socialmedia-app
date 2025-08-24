package com.example.demo.repositories;

import com.example.demo.dto.TagResponseDTO;
import com.example.demo.models.Tags;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface ITagRepository extends ReactiveMongoRepository<Tags, String> {
    Mono<Boolean> existsByTagName(String tagName);
    Mono<Tags> findByTagName(String topicName);
}
