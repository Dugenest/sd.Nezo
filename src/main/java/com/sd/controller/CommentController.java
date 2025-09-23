package com.sd.controller;

import com.sd.data.Comment;
import com.sd.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    // GET - Récupérer tous les commentaires (ou filtrés par utilisateur)
    @GetMapping
    public List<Comment> getAllComments(@RequestParam(required = false) Long idUser) {
        return service.getAllComments(idUser);
    }

    // GET - Récupérer un commentaire par son id
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
        return service.getCommentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Ajouter un commentaire
    @PostMapping
    public Comment addComment(@RequestBody Comment comment) {
        return service.addComment(comment);
    }

    // PUT - Mettre à jour un commentaire
    @PutMapping("/{id}")
    public Comment updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        return service.updateComment(id, comment);
    }

    // DELETE - Supprimer un commentaire
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        service.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH - Valider un commentaire
    @PatchMapping("/{id}/validate")
    public Comment validateComment(@PathVariable Long id) {
        return service.validateComment(id);
    }
}
