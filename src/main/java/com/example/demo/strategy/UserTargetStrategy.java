package com.example.demo.strategy;

import com.example.demo.exception.NotFoundException;
import com.example.demo.models.Users;
import com.example.demo.repositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserTargetStrategy implements ITargetFetchStrategy{

    private final IUserRepository userRepository;

    @Override
    public Mono<String> fetchTargetId(String targetName) {
        return userRepository.findByUserName(targetName)
                .switchIfEmpty(Mono.error(new NotFoundException("Target user not found")))
                .map(Users::getId);
    }

    @Override
    public boolean supports(String targetType) {
        return "user".equalsIgnoreCase(targetType);
    }
}
