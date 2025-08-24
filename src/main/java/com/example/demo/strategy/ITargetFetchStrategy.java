package com.example.demo.strategy;

import reactor.core.publisher.Mono;

public interface ITargetFetchStrategy {
    Mono<String> fetchTargetId(String targetName);
    boolean supports(String targetType);
}
