package com.example.demo.strategy;

import com.example.demo.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TargetStrategyResolver {

    private final List<ITargetFetchStrategy> strategies;

    public Mono<String> getTargetId(String targetType, String targetName) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(targetType))
                .findFirst()
                .map(strategy -> strategy.fetchTargetId(targetName))
                .orElse(Mono.error(new NotFoundException(targetType)));
    }

}
