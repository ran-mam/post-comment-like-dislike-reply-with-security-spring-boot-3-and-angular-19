package com.back.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.entities.Answer;

public interface AnswerRepo extends JpaRepository<Answer, Long> {
    List<Answer> findAllByCommentId(Long commentId);
}
