package com.ssg.api.member.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseDto<T> {
    private int status;
    private String message;
    private T data;

    public static <T> ResponseDto<T> success(T data) {
        return ResponseDto.<T>builder()
                .status(200)
                .message("OK")
                .data(data)
                .build();
    }

    public static <T> ResponseDto<T> error(int status, String message) {
        return ResponseDto.<T>builder()
                .status(status)
                .message(message)
                .data(null)
                .build();
    }
} 