package com.back.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.entities.Likes;

public interface LikeRepo extends JpaRepository<Likes, Long> {

	Likes findByUserId(Long userId);

	Likes findByUserIdAndCommentId(Long userId, Long commentId);

	Likes findByUserIdAndAnswerId(Long userId, Long answerId);
}
