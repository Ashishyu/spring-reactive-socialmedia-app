package com.example.demo.repositories;

import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.models.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.Update;
import reactor.core.publisher.Flux;


public interface IQuestionRepository extends ReactiveMongoRepository<Question, String> {

    //offset based pagination
    @Query("{$or: [{'title': {$regex:?0, $options: i} },{'content': {$regex:?0, $options: i} }] }")
    Flux<Question> findByTitleOrContentContainingIgnoreCase(String searchTerm, Pageable pageable);

    Flux<Question> findByCreatedAtOrderByCreatedAtAsc(String cursor, Pageable pageable);

    Flux<Question> findTop10ByOrderByCreatedAtAsc();

//    @Update(value = "{ '_id': ?0 }", update = "{ '$inc': { 'viewCount': 1 } }")
//    void incrementViewCountById(String id, int delta);

    // Increment viewCount by 1, filtering by id
    @Update("{ '$inc' : { 'viewCount' : 1 } }")
    long findAndIncrementViewCountById(String id);

}
