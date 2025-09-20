package com.sd.service;

import com.sd.data.Comment;
import com.sd.repository.CommentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository repository;

    public CommentService(CommentRepository repository) { this.repository = repository; }

    public Comment addComment(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return repository.save(comment);
    }

    public Comment updateComment(Long id, Comment comment) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setLastname(comment.getLastname());
                    existing.setFirstname(comment.getFirstname());
                    existing.setMessage(comment.getMessage());
                    existing.setPerformance(comment.getPerformance());
                    existing.setValidatedAt(comment.getValidatedAt());
                    existing.setDeletedAt(comment.getDeletedAt());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    public void deleteComment(Long id) { repository.deleteById(id); }

    public Optional<Comment> getCommentById(Long id) { return repository.findById(id); }

    public List<Comment> getAllComments(Long idUser) {
        if (idUser != null && idUser > 0) {
            return repository.findByIdUser(idUser);
        } else {
            return repository.findAll();
        }
    }

    public Comment validateComment(Long id) {
        return repository.findById(id)
                .map(comment -> {
                    comment.setValidatedAt(LocalDateTime.now());
                    return repository.save(comment);
                })
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    @Override
    public String toString() { return "CommentService{" + "repository=" + repository + '}'; }
}
