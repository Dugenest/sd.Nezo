package com.sd.controller;

import com.sd.data.Comment;
import com.sd.service.CommentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) { this.service = service; }

    @GetMapping
    public List<Comment> getAllComments(@RequestParam(required = false) Long idUser) {
        return service.getAllComments(idUser);
    }

    @GetMapping("/{id}")
    public Comment getCommentById(@PathVariable Long id) {
        return service.getCommentById(id).orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    @PostMapping
    public Comment addComment(@RequestBody Comment comment) { return service.addComment(comment); }

    @PutMapping("/{id}")
    public Comment updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        return service.updateComment(id, comment);
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id) { service.deleteComment(id); }

    @PostMapping("/{id}/validate")
    public Comment validateComment(@PathVariable Long id) { return service.validateComment(id); }

    @Override
    public String toString() { return "CommentController{" + "service=" + service + '}'; }
}
