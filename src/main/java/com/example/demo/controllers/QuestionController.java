package com.example.demo.controllers;

import com.example.demo.dto.QuestionRequestDTO;
import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.models.QuestionElasticDocument;
import com.example.demo.services.IQuestionService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("api/questions")
public class QuestionController {

    private final IQuestionService questionService;

    public QuestionController(IQuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/createQuestion")
    public Mono<QuestionResponseDTO> createQuestion(@RequestBody QuestionRequestDTO questionRequestDTO) {
        return questionService.createQuestion(questionRequestDTO)
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(error -> System.out.println("Error creating question: " + error));
    }

    @GetMapping("/getQuestionById/{id}")
    public Mono<QuestionResponseDTO> getQuestionById(@PathVariable String id) {
         Mono<QuestionResponseDTO> questionResponseDTO = questionService.getQuestionById(id)
                .doOnSuccess(response -> System.out.println("Question fetched successfully: " + response))
                .doOnError(error -> System.out.println("Error fetching question: " + error));

         return questionResponseDTO;
    }

    @DeleteMapping("/deleteQuestionById/{id}")
    public Mono<Void> deleteQuestionById(@PathVariable String id) {
        return questionService.deleteQuestionById(id)
                .doOnSuccess(response -> System.out.println("Question deleted successfully: " + response))
                .doOnError(error -> System.out.println("Error deleting question: " + error));
    }

    @GetMapping("/getAllQuestions")
    public Flux<QuestionResponseDTO> getAllQuestions() {
        return questionService.getAllQuestions()
                .doOnSubscribe(response -> System.out.println("Question deleted successfully: " + response))
                .doOnError(error -> System.out.println("Error deleting question: " + error));
    }

    // pagination API
    @GetMapping("/getAllQuestionsP")
    public Flux<QuestionResponseDTO> getAllQuestions(@RequestParam(required = false) String cursor,
                                                     @RequestParam(defaultValue = "10") int size) {
        return questionService.getAllQuestions(cursor, size)
                .doOnError(error -> System.out.println("Error in getAllQuestionsP" + error))
                .doOnComplete(() -> System.out.println("Success in getAllQuestionsP"));
    }

    //offset based pagination
//    @GetMapping("/searchQuestions")
//    public Flux<QuestionResponseDTO> searchQuestions(
//            @RequestParam String query,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//        return questionService.findByTitleOrContentContainingIgnoreCase(query, page, size)
//                .doOnError(error -> System.out.println("Error in searchQuestions" + error));
//                //.doOnComplete(() -> System.out.println("Success in getAllQuestionsP"));
//    }

    @GetMapping("/tag/{tag}")
    public Flux<QuestionResponseDTO> getQuestionsByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return null;
    }

    @GetMapping("/elasticsearch")
    public Flux<QuestionElasticDocument> searchQuestionsByElasticsearch(@RequestParam String query) {
        return questionService.searchQuestionsByElasticsearch(query);
    }

}
