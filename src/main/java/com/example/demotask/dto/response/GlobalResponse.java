package com.example.demotask.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GlobalResponse<T> {

    private boolean success;
    private String message;
    private T data;

    public static <T> GlobalResponse<T> success(String message, T data) {
        return new GlobalResponse<>(true, message, data);
    }

    public static <T> GlobalResponse<T> error(String message) {
        return new GlobalResponse<>(false, message, null);
    }
}