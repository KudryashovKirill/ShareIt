package com.example.shareIt.repository;

import com.example.shareIt.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepositoryJpa extends JpaRepository<Comment, Long> {
    List<Comment> findAllByItemId(Long itemId);

}
