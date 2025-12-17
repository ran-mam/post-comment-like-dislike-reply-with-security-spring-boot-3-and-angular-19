package com.back.test.dto.req;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.back.test.entities.Comment;
import com.back.test.entities.Dislikes;
import com.back.test.entities.Likes;
import com.back.test.entities.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class AnswerReq {
    private Long id;
	private String content;
	private User user;
	private Comment comment;
	private LocalDateTime createdDate;
	private List<Likes> likes;
	private List<Dislikes> dislikes;
}
