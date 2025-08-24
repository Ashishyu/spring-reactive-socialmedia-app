package com.example.demo.services;

import com.example.demo.adapter.QuestionAdapter;
import com.example.demo.dto.PaginatedResponseDTO;
import com.example.demo.dto.QuestionRequestDTO;
import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.models.Pagination;
import com.example.demo.models.Question;
import com.example.demo.models.QuestionElasticDocument;
import com.example.demo.repositories.IQuestionRepository;
import com.example.demo.repositories.QuestionDocumentRepository;
import com.example.demo.utils.cursorUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor // shorthand for constructor based dependency
@SuppressWarnings("All")
public class QuestionService implements IQuestionService{

    private final IQuestionRepository questionRepository;

    private final IQuestionIndexService questionIndexService;

    private final QuestionDocumentRepository questionDocumentRepository;

    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {

        Question question = Question.builder()
                .title(questionRequestDTO.getTitle())
                .content(questionRequestDTO.getContent())
                .createdAt(LocalDateTime.now())
                .updateAt(LocalDateTime.now())
                .build();

//        Mono<QuestionResponseDTO> questionResponseDTO = questionRepository.save(question)
//                .map(QuestionAdapter::toQuestionResponse)
//                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
//                .doOnError(error -> System.out.println("Error creating question: " + error));

       // return questionResponseDTO;

        return questionRepository.save(question)
                .map(savedQuestion -> {
                    questionIndexService.createQuestionIndex(savedQuestion); // dumping the question to elasticsearch
                    return QuestionAdapter.toQuestionResponse(savedQuestion);
                })
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(error -> System.out.println("Error creating question: " + error));

    }

    public Mono<QuestionResponseDTO> getQuestionById(String id) {
        Mono<QuestionResponseDTO> questionResponseDTO = questionRepository.findById(id)
                .map(QuestionAdapter::toQuestionResponse)
                .doOnSuccess(response -> System.out.println("Question fetched successfully: " + response))
                .doOnError(error -> System.out.println("Error fetching question: " + error));

        return questionResponseDTO;
        //Mono<Question> question = questionRepository.findById(id);

    }

    public Mono<Void> deleteQuestionById(String id) {
        return questionRepository.deleteById(id)
                .doOnSuccess(response -> System.out.println("Question deleted successfully: " + response))
                .doOnError(error -> System.out.println("Error deleting question: " + error));
    }

    public Flux<QuestionResponseDTO> getAllQuestions() {
        return questionRepository.findAll()
                .map(QuestionAdapter::toQuestionResponse)
                .doOnSubscribe(response -> System.out.println("Question fetched successfully: " + response))
                .doOnError(error -> System.out.println("Error fetching question: " + error));
    }

    //offset based pagination
    @Override
    public Mono<PaginatedResponseDTO<QuestionResponseDTO>> findByTitleOrContentContainingIgnoreCase(String searchTerm,
                                                                            int page, //offset
                                                                            int size) { // page
        //questionRepository
        Flux<QuestionResponseDTO> question = questionRepository.findByTitleOrContentContainingIgnoreCase(searchTerm, PageRequest.of(page, size))
                .map(QuestionAdapter::toQuestionResponse)
                .doOnError(error -> System.out.println("Error paginating the question" + error))
                .doOnComplete(() -> System.out.println("Paginated successfully!"));

        Mono<Long> totalCount = questionRepository.count();

        //question.collectList() -> Mono<List<QuestionResponseDTO>>
        // -> internally buffers stream of data returned in a list from flux
        //zip waits until both Monos emit their values.
        //Then it combines them into a Tuple2 containing both results.

        // Tuple can take up to 8 sources
        Mono<Tuple2<List<QuestionResponseDTO>, Long>> combinedMono = Mono.zip(question.collectList(), totalCount);

        // Tuple2:
        //  T1 = List<QuestionResponseDTO> | source 1
        //  T2 = Long (total count) | source 2

         Mono<PaginatedResponseDTO<QuestionResponseDTO>> map = combinedMono.map(tuple2 -> {
            List<QuestionResponseDTO> questionResponseDTO = tuple2.getT1();
            long totalRecords = tuple2.getT2();

            long totalPages = (long) Math.ceil((double) totalRecords / size);

            String nextPage = (page + 1 >= totalPages) ? null : String.valueOf(page + 1);
            String prevPage = (page - 1 < 0) ? null : String.valueOf(page - 1);

            Pagination pagination = Pagination.builder()
                    .currPage(Integer.toString(page))
                    .totalPages(Long.toString(totalPages))
                    .nextPage(nextPage)
                    .prevPage(prevPage)
                    .totalRecords(Long.toString(totalRecords))
                    .build();

            return new PaginatedResponseDTO<>(questionResponseDTO, pagination);
        });

        return map;
    }

    //cursor based pagination
    @Override
    public Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size) {
        if (!cursorUtils.isValidCursor(cursor)) {
            return questionRepository.findTop10ByOrderByCreatedAtAsc()
                    .take(size)
                    .map(QuestionAdapter::toQuestionResponse)
                    .doOnError(error -> System.out.println("Error in getAllQuestionsCursor_" + error))
                    .doOnComplete(() -> System.out.println("Success in getAllQuestionCursor_"));
        } else {
            Pageable pageable = PageRequest.of(0, size);
            return questionRepository.findByCreatedAtOrderByCreatedAtAsc(cursor, pageable)
                    .map(QuestionAdapter::toQuestionResponse)
                    .doOnError(error -> System.out.println("Error in getAllQuestionsCursor" + error))
                    .doOnComplete(() -> System.out.println("Success in getAllQuestionCursor"));

        }
    }

    @Override
    public Flux<QuestionElasticDocument> searchQuestionsByElasticsearch(String query) {
        return questionDocumentRepository.findByTitleContainingOrContentContaining(query, query)
                .doOnError(error -> System.out.println("Error in searchQuestionsByElasticsearch" + error))
                .doOnComplete(() -> System.out.println("Success in searchQuestionsByElasticsearch"));
    }

}
