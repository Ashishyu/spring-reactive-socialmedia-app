package com.example.demo.repositories;

import com.example.demo.models.Like;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends ReactiveMongoRepository<Like, String> {
    @Update("{ '$inc' : { 'viewCount' : 1 } }")
    long findAndIncrementViewCountById(String id);
}
