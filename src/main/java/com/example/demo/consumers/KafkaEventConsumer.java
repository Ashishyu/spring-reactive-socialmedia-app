package com.example.demo.consumers;

import com.example.demo.config.KafkaConsumerConfig;
import com.example.demo.events.FollowCountEvent;
import com.example.demo.events.ViewCountEvent;
import com.example.demo.models.Question;
import com.example.demo.repositories.IQuestionRepository;
import com.example.demo.repositories.ITagRepository;
import com.example.demo.repositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@RequiredArgsConstructor
public class KafkaEventConsumer {

    //private final ConcurrentKafkaListenerContainerFactory<String, Object> concurrentKafkaListenerContainerFactory;

    private final IQuestionRepository questionRepository;
    private final IUserRepository userRepository;
    private final ITagRepository tagRepository;

    /*@KafkaListener(topics = "view-count-topic", groupId = "view-count-consumer")
    public void listener(ViewCountEvent viewCountEvent) {
        if (viewCountEvent.getTargetType().equals("Question")) {
            questionRepository.findAndIncrementViewCountById(viewCountEvent.getTargetId());
        } /*else if (viewCountEvent.getTargetType().equals("Answer")) {

        } else if (viewCountEvent.getTargetType().equals("Like")) {

        }*/ //to-do...
    //}

    @KafkaListener(
            topics = KafkaConsumerConfig.TOPIC_NAME,
            groupId = "view-count-consumer",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleViewCountEvent(ViewCountEvent viewCountEvent) {
        questionRepository.findById(viewCountEvent.getTargetId())
                .flatMap(question -> {
                    System.out.println("Incrementing view count for question: " + question.getId());
                    Integer views = question.getViews();
                    question.setViews(views == null ? 0 : views + 1);
                    return questionRepository.save(question);
                })
                .subscribe(updatedQuestion -> {
                    System.out.println("View count incremented for question: " + updatedQuestion.getId());
                }, error -> {
                    System.out.println("Error incrementing view count for question: " + error.getMessage());
                });
    }


    @KafkaListener(
            topics = KafkaConsumerConfig.FOLLOW_COUNT_TOPIC,
            groupId = "follow-count-consumer",
            containerFactory = "followCountKafkaListenerContainerFactory"
    )
    public void handleFollowCountEvent(FollowCountEvent followCountEvent) {
        userRepository.findById(followCountEvent.getFollowerId())
                .flatMap(user  -> {
                    System.out.println("Incrementing following count for user: " + user .getId());
                    user .setFollowingCount(user .getFollowingCount() + 1);
                    return userRepository.save(user );
                })
                .subscribe(updatedUser -> {
                    System.out.println("Following count incremented for user: " + updatedUser.getId());
                }, error -> {
                    System.out.println("Error incrementing following count for user: " + error.getMessage());
                });

        if ("user".equalsIgnoreCase(followCountEvent.getTargetType())) {
            userRepository.findById(followCountEvent.getFollowingId())
                    .flatMap(user -> {
                        System.out.println("Incrementing follower count for user: " + user.getId());
                        user.setFollowerCount(user.getFollowerCount() + 1);
                        return userRepository.save(user);
                    })
                    .subscribe(updatedUser -> {
                        System.out.println("Follower count incremented for user: " + updatedUser.getId());
                    }, error -> {
                        System.out.println("Error incrementing follower count for user: " + error.getMessage());
                    });
        } else if ("target".equalsIgnoreCase(followCountEvent.getTargetType())) {
            tagRepository.findById(followCountEvent.getFollowingId())
                    .flatMap(tag -> {
                        System.out.println("Incrementing follower count for tag: " + tag.getTagId());
                        tag.setTagFollowers(tag.getTagFollowers() + 1);
                        return tagRepository.save(tag);
                    })
                    .subscribe(updatedTag -> {
                        System.out.println("Follower count incremented for tag: " + updatedTag.getTagId());
                    }, error -> {
                        System.out.println("Error incrementing follower count for tag: " + error.getMessage());
                    });
        }

    }


// interfcae ViewCountIncrStrategy

// QuestionViewCountIncrementStrategy

// AnswerViewCountIncrementStrategy

// ViewCountStrategyFactory

}
