package com.example.demo.repositories;

import com.example.demo.models.Answer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

@Repository
public interface IAnswerRepository extends ReactiveMongoRepository<Answer, String> {
    @Update("{ '$inc' : { 'viewCount' : 1 } }")
    long findAndIncrementViewCountById(String id);
}
