package com.example.demo.services;

import com.example.demo.adapter.UserAdaptor;
import com.example.demo.dto.FollowResponseDTO;
import com.example.demo.dto.ResponseDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.models.Follows;
import com.example.demo.models.Users;
import com.example.demo.repositories.IFollowRepositorty;
import com.example.demo.repositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService implements  IUserService {
    private final IUserRepository userRepository;

    @Override
    public Mono<UserResponseDTO> createUser(UserRequestDTO userRequestDTO) {

        Users user = UserAdaptor.toUser(userRequestDTO);

        return userRepository.save(user)
                .map(UserAdaptor::toUserResponseDTO)
                .doOnSuccess(response -> System.out.println("User created successfully!" + response))
                .doOnError(response -> System.out.println("Error creating user!" + response));

    }

    @Override
    public Mono<UserResponseDTO> getUserById(String userName) {
        return userRepository.findByUserName(userName)
                .map(UserAdaptor::toUserResponseDTO)
                .doOnSuccess(response -> System.out.println("User fetched successfully!" + response))
                .doOnError(response -> System.out.println("Error fetching user!" + response));
    }

    @Override
    public Mono<Boolean> existsByUsername(String userName) {
        return userRepository.existsByUserName(userName);
    }


}
