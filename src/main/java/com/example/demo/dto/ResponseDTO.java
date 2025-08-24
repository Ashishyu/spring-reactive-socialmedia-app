package com.example.demo.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseDTO<T> {
    private boolean success;
    private int code;
    private String message;
    private T data;

    public static <T> ResponseDTO<T> success(T data, String message) {
        return new ResponseDTO<>(true, 200, message, data);
    }

    public static <T> ResponseDTO<T> error(int code, String message) {
        return new ResponseDTO<>(false, code, message, null);
    }

}

