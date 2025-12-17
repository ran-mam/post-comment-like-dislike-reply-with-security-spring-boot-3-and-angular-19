package com.back.test.dto.res;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(value = JsonInclude.Include.NON_NULL)
public record CommentRes(
         Long id,
         String content,
         LocalDateTime createdDate,
         Long productId,
         Long userId,
         String userName,
         int countAnswer,
         int countLike,
         int countDislike,
         boolean selfLike,
         boolean selfDislike
) { }
