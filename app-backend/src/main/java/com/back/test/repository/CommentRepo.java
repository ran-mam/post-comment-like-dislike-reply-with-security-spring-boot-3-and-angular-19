package com.back.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.entities.Comment;

public interface CommentRepo extends JpaRepository<Comment, Long> {
	
    List<Comment> findAllByProductId(Long productId);

}
