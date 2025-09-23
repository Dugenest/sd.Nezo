package com.sd.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Objects;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "comments")
@SQLDelete(sql = "UPDATE comments SET deleted_at = NOW() WHERE id_comment = ?")
@SQLRestriction("deleted_at IS NULL")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comment")
    private Long idComment;

    @NotBlank
    @Column(nullable = false)
    private String lastname;

    @NotBlank
    @Column(nullable = false)
    private String firstname;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @NotBlank
    @Column(nullable = false)
    private String performance;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "validated_at")
    private LocalDateTime validatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_user", nullable = false)
    private User user;

    // --- Constructeurs ---
    public Comment() {}

    public Comment(String lastname, String firstname, String message, String performance, User user) {
        this.lastname = lastname;
        this.firstname = firstname;
        this.message = message;
        this.performance = performance;
        this.user = user;
    }

    // --- Callbacks ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        // Si besoin, tu peux mettre à jour autre chose ici
    }

    // --- Getters & Setters ---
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

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    // --- equals & hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Comment)) return false;
        Comment comment = (Comment) o;
        return Objects.equals(idComment, comment.idComment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idComment);
    }

    // --- toString ---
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
                ", userId=" + (user != null ? user.getIdUser() : null) +
                '}';
    }
}
