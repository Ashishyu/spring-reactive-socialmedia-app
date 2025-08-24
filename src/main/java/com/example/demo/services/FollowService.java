package com.example.demo.services;

import com.example.demo.adapter.FollowsAdapter;
import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.events.FollowCountEvent;
import com.example.demo.exception.NotFoundException;
import com.example.demo.models.Follows;
import com.example.demo.producers.kafkaEventProducer;
import com.example.demo.repositories.IFollowRepositorty;
import com.example.demo.repositories.ITagRepository;
import com.example.demo.repositories.IUserRepository;
import com.example.demo.strategy.TargetStrategyResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FollowService implements IFollowService {

    private final IUserRepository userRepository;
    private final TargetStrategyResolver targetStrategyResolver;
    private final IFollowRepositorty followRepository;
    private final kafkaEventProducer kafkaEventProducer;

    private Mono<FollowResponseDTO> saveFollow(Follows follow) {
        return followRepository.save(follow)
                .map(FollowsAdapter::toFollowResponseDTO)
                .doOnError(reponse -> System.out.println("Error creating follow"))
                .doOnSuccess(response -> {
                    System.out.println("Follow created successfully: " + response);
                    FollowCountEvent followCountEvent = FollowCountEvent.builder()
                                            .followingId(follow.getTargetId())
                                            .followerId(follow.getFollowerId())
                                            .targetType(follow.getTargetType())
                                            .build();
                    kafkaEventProducer.publishFollowCountEvent(followCountEvent);
                });
    }

    @Override
    public Mono<FollowResponseDTO> createFollow(String followerUsername, String targetName, String targetType) {

        return userRepository.findByUserName(followerUsername)
                .switchIfEmpty(Mono.error(new NotFoundException("Follower not found")))
                .flatMap(follower ->
                        targetStrategyResolver.getTargetId(targetType, targetName)
                                .flatMap(targetId -> {

                                    Follows followsToSave = FollowsAdapter.toFollow(follower.getId(),
                                            targetId,
                                            targetType);

                                    return saveFollow(followsToSave);
                                })
                );
    }

    @Override
    public Mono<Follows> removeFollow(String followerId, String targetId) {
        return null;
    }




    /*@Override
    public Mono<FollowResponseDTO> createFollow(String followerUsername, String targetName, String targetType) {

        Follows follow = Follows.builder()
                .targetType(targetType)
                .createdAt(LocalDateTime.now())
                .build();

        return userRepository.findByUserName(followerUsername)
                .switchIfEmpty(Mono.error(new RuntimeException("Follower not found")))
                .flatMap(follower -> {
                    if ("user".equalsIgnoreCase(targetType)) {
                        return userRepository.findByUserName(targetName)
                                .switchIfEmpty(Mono.error(new RuntimeException("Target user not found")))
                                .flatMap(targetUser -> {
                                    follow.setFollowerId(follower.getId());
                                    follow.setTargetId(targetUser.getId());
                                    return followRepository.save(follow)
                                            .map(FollowsAdapter::toFollowResponseDTO);
                                });
                    } else if ("tag".equalsIgnoreCase(targetType)) {
                        return tagRepository.findByTopicName(targetName)
                                .switchIfEmpty(Mono.error(new RuntimeException("Target topic not found")))
                                .flatMap(targetTopic -> {
                                    follow.setFollowerId(follower.getId());
                                    follow.setTargetId(targetTopic.getTagId());
                                    return followRepository.save(follow)
                                            .map(FollowsAdapter::toFollowResponseDTO);
                                });
                    } else {
                        return Mono.error(new RuntimeException("Invalid targetType"));
                    }
                });*/




//        //validates follower
//        if(isValidUser(followerId) == null)
//            throw new UserNotFoundException("User with id: " + followerId + " does not exist.");
//
//        //validates target
//        if ("User".equals(targetType) && isValidUser(targetId) == null)
//            throw new UserNotFoundException("Target with id: " + targetId + " does not exist.");
//        else if ("Tag".equals(targetType) && tagService.isValidTag(targetId) != null) {
//            throw new UserNotFoundException("Target with id: " + targetId + " does not exist.");
//        }

       // Mono<TagResponseDTO> tag = tagService.getTag(targetId);

//        return Mono.zip(userService.existsByUsername(followerId),
//                        userService.existsByUsername(targetId),
//                        tagService.isValidTag(targetId),
//                        tagService.getTag(targetId))
//                .flatMap(tuple -> {
//                    boolean userExists = tuple.getT1();
//                    boolean tagExists =  tuple.getT2();
//                    boolean targetUserExists = tuple.getT3();
//                    TagResponseDTO tag = tuple.getT4();
//
//                    if (userExists && tagExists) {
//                        return followRepositorty.save(follow)
//                                .map(FollowsAdapter::toFollowResponseDTO)
//                                .doOnSuccess(response -> System.out.println("Follow Successful!" + response))
//                                .doOnError(response -> System.out.println("Follow Unsuccessful!" + response))
//                    } else if (!userExists) {
//                        return Mono.error(new UserNotFoundException("User not found: " + followerId));
//                    } else {
//                        return Mono.error(new UserNotFoundException("Tag not found: " + targetId));
//                    }
//                });

    //}


}
