package com.back.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.entities.Dislikes;

public interface DislikeRepo extends JpaRepository<Dislikes, Long> {
	
	Dislikes findByUserId(Long customerId);
	
	Dislikes findByUserIdAndCommentId(Long userId, Long commentId);
	
	Dislikes findByUserIdAndAnswerId(Long userId, Long answerId);
}
