package com.example.demo.controllers;

import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.dto.ResponseDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.services.IFollowService;
import com.example.demo.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final IUserService userService;
    private final IFollowService followService;

    @PostMapping("/createUser")
    public Mono<ResponseEntity<ResponseDTO<UserResponseDTO>>> createUser(@RequestBody UserRequestDTO UserResponseDTO) {

        return userService.existsByUsername(UserResponseDTO.getUserName())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.just(
                                ResponseEntity
                                        .status(HttpStatus.CONFLICT)
                                        .body(ResponseDTO.error(409, "Username '" + UserResponseDTO.getUserName() + "' is already taken"))
                        );
                    }
                    return userService.createUser(UserResponseDTO)
                            .map(createdUser ->
                                    ResponseEntity
                                            .status(HttpStatus.CREATED)
                                            .body(ResponseDTO.success(createdUser, "User created successfully!"))
                            );
                });

//        return userService.createUser(userRequestDTO)
//                .doOnError(response -> System.out.println("Error creating user!"))
//                .doOnSuccess(response -> System.out.println("User created successfully!"));
    }

    @GetMapping("/getUser")
    public Mono<ResponseEntity<ResponseDTO<UserResponseDTO>>> getUser(@RequestParam  String userName) {

        return userService.existsByUsername(userName)
                .flatMap(exists -> {
                    if (exists) {
                        return userService.getUserById(userName)
                                .map(response ->
                                        ResponseEntity
                                                .status(HttpStatus.OK)
                                                .body(ResponseDTO.success(response, "Data Fetched Successfully!"))
                                );
                    }
                    return Mono.just(
                            ResponseEntity
                                    .status(HttpStatus.NOT_FOUND)
                                    .body(ResponseDTO.error(404, "UserName '" + userName + "' does not exists"))
                    );
                });

    }

//    @PostMapping("/follow")
//    public Mono<ResponseEntity<ResponseDTO<FollowResponseDTO>>> createFollow(@RequestParam String userId,
//                                                                             @RequestParam String targetId,
//                                                                            @RequestParam String targetType) {
//
//        return userService.createFollow(userId, targetId, targetType);
//
//    }























//        Mono<Boolean> isValidFollower = userService.existsByUsername(userId); // validate follower
//        Mono<Boolean> isValidTarget = userService.existsByUsername(targetId); // validate target

       /* return userService.existsByUsername(userId)
                .flatMap(follower -> {
                        if (follower) {
                              userService.existsByUsername(targetId)
                                    .flatMap(target -> {
                                        if (target) {
                                            return followService.createFollow(userId, targetId, targetType)
                                                    .map(response -> Mono.just(
                                                            ResponseEntity
                                                                    .status(HttpStatus.CREATED)
                                                                    .body(ResponseDTO.success(response,"'" + userId + "' is now following '" + targetId + "'"))
                                                    ));
                                        }
                                        return Mono.just(
                                                ResponseEntity
                                                        .status(HttpStatus.NOT_FOUND)
                                                        .body(ResponseDTO.error(404, targetId + " does not exist."))
                                        );
                                    });
                        }
                        return Mono.just(
                                ResponseEntity
                                        .status(HttpStatus.NOT_FOUND)
                                        .body(ResponseDTO.error(404, userId + " does not exist."))
                        );
        }); */

  //  }

}
