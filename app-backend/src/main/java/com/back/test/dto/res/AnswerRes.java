package com.back.test.dto.res;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(value = JsonInclude.Include.NON_NULL)
public record AnswerRes (
    Long id,
    String content,
    Long userId,
    String userName,
    LocalDateTime createdDate,
    boolean selfLike,
    boolean selfDislike,
    int countLike,
    int countDislike
) {}

