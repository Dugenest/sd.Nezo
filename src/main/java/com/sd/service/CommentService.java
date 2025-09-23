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

    public CommentService(CommentRepository repository) {
        this.repository = repository;
    }

    // Ajouter un commentaire
    public Comment addComment(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return repository.save(comment);
    }

    // Mettre à jour un commentaire
    public Comment updateComment(Long id, Comment comment) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setLastname(comment.getLastname());
                    existing.setFirstname(comment.getFirstname());
                    existing.setMessage(comment.getMessage());
                    existing.setPerformance(comment.getPerformance());
                    existing.setValidatedAt(comment.getValidatedAt());
                    existing.setDeletedAt(comment.getDeletedAt());
                    existing.setUser(comment.getUser());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    // Supprimer un commentaire (soft delete géré par @SQLDelete)
    public void deleteComment(Long id) {
        repository.deleteById(id);
    }

    // Récupérer un commentaire par son id
    public Optional<Comment> getCommentById(Long id) {
        return repository.findById(id);
    }

    // Récupérer tous les commentaires ou ceux d’un utilisateur
    public List<Comment> getAllComments(Long idUser) {
        if (idUser != null && idUser > 0) {
            return repository.findByUser_IdUser(idUser);
        } else {
            return repository.findAll();
        }
    }

    // Valider un commentaire
    public Comment validateComment(Long id) {
        return repository.findById(id)
                .map(comment -> {
                    comment.setValidatedAt(LocalDateTime.now());
                    return repository.save(comment);
                })
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }
}
