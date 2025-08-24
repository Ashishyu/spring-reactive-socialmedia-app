package com.example.demo.repositories;

import com.example.demo.models.Follows;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface IFollowRepositorty extends ReactiveMongoRepository<Follows, String> {
}
