package com.example.demo.exception;

import lombok.*;

import java.time.LocalDateTime;

//custom error response
@Getter
@Setter
@NoArgsConstructor
@Builder
public class ErrorResponse extends RuntimeException {

    private int status;

    private String message;

    private LocalDateTime timeStamp;

    public ErrorResponse(int status, String message, LocalDateTime timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }

}
