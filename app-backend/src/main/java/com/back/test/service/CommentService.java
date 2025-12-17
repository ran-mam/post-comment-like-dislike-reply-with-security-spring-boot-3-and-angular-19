package com.back.test.service;

import java.util.List;

import com.back.test.dto.res.AnswerRes;
import com.back.test.dto.res.CommentRes;
import org.springframework.security.core.Authentication;

import com.back.test.entities.Answer;
import com.back.test.entities.Comment;

public interface CommentService {

	void addComment(Authentication authentication, Long productId, Comment comment);
	
	List<CommentRes> getAllComment(Authentication authentication, Long laptopId);

	void deleteCommentById(Long id);
	
	void likeComment(Authentication authentication, Long commentId);

	void dislikeComment(Authentication authentication, Long commentId);

	// --------------------------ANSWER-----------------------------
	List<AnswerRes> getAllAnswersByCommentId(Authentication authentication, Long commentId);

	void addAnswerToComment(Authentication authentication, Long commentId, Answer req);

	void likeAnswer(Authentication authentication, Long answerId);

	void dislikeAnswer(Authentication authentication, Long answerId);

	void deleteAnswerById(Long id);
}
