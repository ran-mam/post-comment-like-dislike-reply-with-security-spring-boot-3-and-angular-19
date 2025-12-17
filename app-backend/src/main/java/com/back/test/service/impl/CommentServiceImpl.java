package com.back.test.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.back.test.dto.res.AnswerRes;
import com.back.test.dto.res.CommentRes;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.back.test.entities.Answer;
import com.back.test.entities.Comment;
import com.back.test.entities.Dislikes;
import com.back.test.entities.Likes;
import com.back.test.entities.Product;
import com.back.test.entities.User;
import com.back.test.mapper.AnswerMapper;
import com.back.test.mapper.CommentMapper;
import com.back.test.repository.AnswerRepo;
import com.back.test.repository.CommentRepo;
import com.back.test.repository.DislikeRepo;
import com.back.test.repository.LikeRepo;
import com.back.test.repository.ProductRepository;
import com.back.test.repository.UserRepo;
import com.back.test.service.CommentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentServiceImpl implements CommentService {

	private final CommentRepo commentRepo;
	private final UserRepo userRepo;
	private final LikeRepo likeRepo;
	private final DislikeRepo dislikeRepo;
	private final AnswerRepo answerRepo;
	private final ProductRepository productRepo;
	
	private final CommentMapper commentMapper;
	private final AnswerMapper answerMapper;

	@Override
	public void addComment(Authentication authentication, Long laptopId, Comment comment) {
		User user = getAuthEmail(authentication.getName());
		Product laptop = productRepo.findById(laptopId).orElse(null);
		
		comment.setUser(user);
		comment.setProduct(laptop);

		commentRepo.save(comment);
	}

	@Override
	public List<CommentRes> getAllComment(Authentication authentication, Long productId) {
		String currentUserEmail = authentication.getName();
		List<Comment> comments = commentRepo.findAllByProductId(productId);
		
		return comments
				.stream()
				.map(comment -> commentMapper.toRes(comment, currentUserEmail))
				.collect(Collectors.toList());
	}

	@Override
	public void deleteCommentById(Long id) {
		commentRepo.deleteById(id);
	}

	@Override
	public void likeComment(Authentication authentication, Long commentId) {
		User user = getAuthEmail(authentication.getName());
		Likes _like = likeRepo.findByUserIdAndCommentId(user.getId(), commentId);
		Dislikes _dislike = dislikeRepo.findByUserIdAndCommentId(user.getId(), commentId);
		if (_like == null) {
			Comment comment = commentRepo.findById(commentId).orElseThrow();
			Likes like = new Likes();
			like.setUser(user);
			like.setComment(comment);

			if (_dislike == null)
				likeRepo.save(like);
			else {
				dislikeRepo.deleteById(_dislike.getId());
				likeRepo.save(like);
			}
		} else
			likeRepo.deleteById(_like.getId());
	}

	@Override
	public void dislikeComment(Authentication authentication, Long commentId) {
		User user = getAuthEmail(authentication.getName());
		Dislikes _dislike = dislikeRepo.findByUserIdAndCommentId(user.getId(), commentId);
		Likes _like = likeRepo.findByUserIdAndCommentId(user.getId(), commentId);
		if (_dislike == null) {
			Comment comment = commentRepo.findById(commentId).orElseThrow();
			Dislikes dislike = new Dislikes();
			dislike.setUser(user);
			dislike.setComment(comment);
			if (_like == null)
				dislikeRepo.save(dislike);
			else {
				likeRepo.deleteById(_like.getId());
				dislikeRepo.save(dislike);
			}
		} else
			dislikeRepo.deleteById(_dislike.getId());
	}

	// --------------------------ANSWER-----------------------------
	@Override
	public List<AnswerRes> getAllAnswersByCommentId(Authentication authentication, Long commentId) {
		String currentUserEmail = authentication.getName();
		List<Answer> answers = answerRepo.findAllByCommentId(commentId);
		
		return answers
				.stream()
				.map(answer -> answerMapper.toRes(answer, currentUserEmail))
				.collect(Collectors.toList());
	}

	@Override
	public void addAnswerToComment(Authentication authentication, Long commentId, Answer answer) {
		User user = getAuthEmail(authentication.getName());
		Comment comment = commentRepo.findById(commentId).orElse(null);
		answer.setUser(user);
		answer.setComment(comment);

		answerRepo.save(answer);
	}

	public void likeAnswer(Authentication authentication, Long answerId) {
		User user = getAuthEmail(authentication.getName());
		Likes _like = likeRepo.findByUserIdAndAnswerId(user.getId(), answerId);
		Dislikes _dislike = dislikeRepo.findByUserIdAndAnswerId(user.getId(), answerId);
		if (_like == null) {
			Answer answer = answerRepo.findById(answerId).orElseThrow();
			Likes like = new Likes();
			like.setUser(user);
			like.setAnswer(answer);

			if (_dislike == null)
				likeRepo.save(like);
			else {
				dislikeRepo.deleteById(_dislike.getId());
				likeRepo.save(like);
			}
		} else
			likeRepo.deleteById(_like.getId());
	}

	@Override
	public void dislikeAnswer(Authentication authentication, Long answerId) {
		User user = getAuthEmail(authentication.getName());
		Dislikes _dislike = dislikeRepo.findByUserIdAndAnswerId(user.getId(), answerId);
		Likes _like = likeRepo.findByUserIdAndAnswerId(user.getId(), answerId);
		if (_dislike == null) {
			Answer answer = answerRepo.findById(answerId).orElseThrow();
			Dislikes dislike = new Dislikes();
			dislike.setUser(user);
			dislike.setAnswer(answer);
			if (_like == null)
				dislikeRepo.save(dislike);
			else {
				likeRepo.deleteById(_like.getId());
				dislikeRepo.save(dislike);
			}
		} else
			dislikeRepo.deleteById(_dislike.getId());
	}

	@Override
	public void deleteAnswerById(Long id) {
		answerRepo.deleteById(id);
	}

	private User getAuthEmail(String email) {
		return userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
	}
}
