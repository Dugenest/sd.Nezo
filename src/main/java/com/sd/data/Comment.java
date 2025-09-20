package com.sd.data;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comment")
    private Long idComment;

    @Column(nullable = false)
    private String lastname;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false)
    private String performance;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "validated_at")
    private LocalDateTime validatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "id_user", nullable = false)
    private Long idUser;

    public Comment() {}

    public Comment(String lastname, String firstname, String message, String performance, Long idUser) {
        this.lastname = lastname;
        this.firstname = firstname;
        this.message = message;
        this.performance = performance;
        this.idUser = idUser;
        this.createdAt = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getIdComment() { return idComment; }
    public void setIdComment(Long idComment) { this.idComment = idComment; }
    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPerformance() { return performance; }
    public void setPerformance(String performance) { this.performance = performance; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getValidatedAt() { return validatedAt; }
    public void setValidatedAt(LocalDateTime validatedAt) { this.validatedAt = validatedAt; }
    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }
    public Long getIdUser() { return idUser; }
    public void setIdUser(Long idUser) { this.idUser = idUser; }

    @Override
    public String toString() {
        return "Comment{" +
                "idComment=" + idComment +
                ", lastname='" + lastname + '\'' +
                ", firstname='" + firstname + '\'' +
                ", message='" + message + '\'' +
                ", performance='" + performance + '\'' +
                ", createdAt=" + createdAt +
                ", validatedAt=" + validatedAt +
                ", deletedAt=" + deletedAt +
                ", idUser=" + idUser +
                '}';
    }
}

