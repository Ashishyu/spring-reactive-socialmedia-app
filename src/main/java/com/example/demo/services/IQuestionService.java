package com.example.demo.services;

import com.example.demo.dto.PaginatedResponseDTO;
import com.example.demo.dto.QuestionRequestDTO;
import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.models.Question;
import com.example.demo.models.QuestionElasticDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IQuestionService {

    Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO);

    Mono<QuestionResponseDTO> getQuestionById(String id);

    Mono<Void> deleteQuestionById(String id);

    Flux<QuestionResponseDTO> getAllQuestions();

    Mono<PaginatedResponseDTO<QuestionResponseDTO>> findByTitleOrContentContainingIgnoreCase(String searchTerm,
                                                                                             int offset,
                                                                                             int page);

    Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size);


    Flux<QuestionElasticDocument> searchQuestionsByElasticsearch(String query);
}
