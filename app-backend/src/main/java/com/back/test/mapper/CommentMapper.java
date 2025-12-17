package com.back.test.mapper;

import java.util.List;

import com.back.test.dto.req.CommentReq;
import com.back.test.dto.res.CommentRes;
import org.springframework.stereotype.Service;

import com.back.test.entities.Comment;
import com.back.test.entities.Dislikes;
import com.back.test.entities.Likes;

@Service
public class CommentMapper {
	public CommentRes toRes(Comment comment, String authEmail) {
		return new CommentRes(
				comment.getId(),
				comment.getContent(),
				comment.getCreatedDate(),
				comment.getProduct().getId(),
				comment.getUser().getId(),
				comment.getUser().getLastName(),
				comment.getAnswers().size(),
				comment.getLikes().size(),
				comment.getDislikes().size(),
				isSelfLike(comment.getLikes(), authEmail),
				isSelfDislike(comment.getDislikes(), authEmail)
		);
	}

	public Comment toEntity(CommentReq req) {
		return Comment.builder()
				.id(req.getId())
				.user(req.getUser())
				.product(req.getProduct())
				.build();
	}
	
	private boolean isSelfLike(List<Likes> likes,String authEmail) {
		for (Likes like : likes) {
			if (authEmail.equals(like.getUser().getEmail()))
				return true;
		}
		return false;
	}
	
	private boolean isSelfDislike(List<Dislikes> dislikes,String authEmail) {
		for (Dislikes dislike : dislikes) {
			if (authEmail.equals(dislike.getUser().getEmail()))
				return true;
		}
		return false;
	}
}
