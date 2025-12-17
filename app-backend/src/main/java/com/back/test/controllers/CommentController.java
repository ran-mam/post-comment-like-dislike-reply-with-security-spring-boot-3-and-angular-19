package com.back.test.controllers;

import java.util.List;

import com.back.test.dto.res.AnswerRes;
import com.back.test.dto.res.CommentRes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.back.test.entities.Answer;
import com.back.test.entities.Comment;
import com.back.test.service.CommentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/comment")
@RequiredArgsConstructor
public class CommentController {

	private final CommentService commentService;

	@GetMapping("/{productId}/all")
	public ResponseEntity<List<CommentRes>> getAllComment(Authentication authentication, @PathVariable Long productId) {
		return ResponseEntity.ok(commentService.getAllComment(authentication, productId));
	}

	@GetMapping("/{commentId}/answer/all")
	public ResponseEntity<List<AnswerRes>> getAllAnswer(Authentication authentication, @PathVariable Long commentId) {
		return ResponseEntity.ok(commentService.getAllAnswersByCommentId(authentication, commentId));
	}

	@PostMapping("/{productId}/add")
	@ResponseStatus(HttpStatus.CREATED)
	public void addComment(Authentication authentication, @PathVariable Long productId, @RequestBody Comment comment) {
		commentService.addComment(authentication, productId, comment);
	}

	@PostMapping("/like")
	public void likeComment(Authentication authentication, @RequestParam Long commentId) {
		commentService.likeComment(authentication, commentId);
	}

	@PostMapping("/dislike")
	public void dislikeComment(Authentication authentication, @RequestParam Long commentId) {
		commentService.dislikeComment(authentication, commentId);
	}

	@DeleteMapping("/delete/{id}")
	@ResponseStatus(HttpStatus.OK)
	public void deleteComment(@PathVariable Long id) {
		commentService.deleteCommentById(id);
	}

	@PostMapping("/{commentId}/answer")
	public void addAnswer(Authentication authentication, @PathVariable Long commentId,
			@RequestBody Answer answer) {
		commentService.addAnswerToComment(authentication, commentId, answer);
	}

	@PostMapping("/answer/like")
	public void likeAnswer(Authentication authentication, @RequestParam Long answerId) {
		commentService.likeAnswer(authentication, answerId);
	}

	@PostMapping("/answer/dislike")
	public void dislikeAnswer(Authentication authentication, @RequestParam Long answerId) {
		commentService.dislikeAnswer(authentication, answerId);
	}

	@DeleteMapping("/delete/{id}/answer")
	@ResponseStatus(HttpStatus.OK)
	public void deleteAnswer(@PathVariable Long id) {
		commentService.deleteAnswerById(id);
	}
}
