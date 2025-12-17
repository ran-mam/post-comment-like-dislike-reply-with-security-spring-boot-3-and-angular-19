package com.back.test.mapper;

import java.util.List;

import com.back.test.dto.req.AnswerReq;
import com.back.test.dto.res.AnswerRes;
import org.springframework.stereotype.Service;

import com.back.test.entities.Answer;
import com.back.test.entities.Dislikes;
import com.back.test.entities.Likes;

@Service
public class AnswerMapper {

	public AnswerRes toRes(Answer answer, String authEmail) {
		return new AnswerRes(
				answer.getId(),
				answer.getContent(),
				answer.getUser().getId(),
				answer.getUser().getUsername(),
				answer.getCreatedDate(),
				isSelfLike(answer.getLikes(), authEmail),
				isSelfDislike(answer.getDislikes(), authEmail),
				answer.getLikes().size(),
				answer.getDislikes().size()
		);
	}

	public Answer toEntity(AnswerReq dto) {
		return Answer.builder()
				.id(dto.getId())
				.comment(dto.getComment())
				.createdDate(dto.getCreatedDate())
				.user(dto.getUser())
				.content(dto.getContent())
				.likes(dto.getLikes())
				.dislikes(dto.getDislikes())
				.build();
	}

	private boolean isSelfLike(List<Likes> likes, String authEmail) {
		for (Likes like : likes) {
			if (authEmail.equals(like.getUser().getEmail()))
				return true;
		}
		return false;
	}

	private boolean isSelfDislike(List<Dislikes> dislikes, String authEmail) {
		for (Dislikes dislike : dislikes) {
			if (authEmail.equals(dislike.getUser().getEmail()))
				return true;
		}
		return false;
	}
}

