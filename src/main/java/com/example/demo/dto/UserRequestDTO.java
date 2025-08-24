package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {

    @NotBlank(message = "userName is required")
    @Size(min = 5, max = 100, message = "userName must be between 5 and 100 characters")
    private String userName;

    @NotBlank(message = "password is required")
    @Size(min = 5, max = 100, message = "password must be between 5 and 100 characters")
    private String password;

    @NotBlank(message = "Full Name is required")
    private String FullName;

    private String email;
}
