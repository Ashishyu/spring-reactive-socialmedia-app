package com.example.demo.repositories;

import com.example.demo.models.Users;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface IUserRepository extends ReactiveMongoRepository<Users, String> {

    Mono<Boolean> existsByUserName(String userName);
    Mono<Users> findByUserName(String userName);

}
