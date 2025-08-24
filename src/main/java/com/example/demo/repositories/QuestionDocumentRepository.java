package com.example.demo.repositories;

import com.example.demo.models.QuestionElasticDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import org.springframework.data.elasticsearch.repository.config.EnableReactiveElasticsearchRepositories;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.util.List;

public interface QuestionDocumentRepository extends ReactiveElasticsearchRepository<QuestionElasticDocument, String> {

    Flux<QuestionElasticDocument> findByTitleContainingOrContentContaining(String title, String content);

}
