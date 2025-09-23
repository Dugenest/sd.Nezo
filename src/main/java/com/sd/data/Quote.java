package com.sd.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "quotes")
public class Quote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_quote")
    private Long idQuote;

    @NotBlank
    @Column(name = "titleQuote", nullable = false)
    private String titleQuote;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String quote;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    // --- Constructeurs ---
    public Quote() {}

    public Quote(String titleQuote, String quote) {
        this.titleQuote = titleQuote;
        this.quote = quote;
    }

    // --- Hooks JPA ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---
    public Long getIdQuote() { return idQuote; }
    public void setIdQuote(Long idQuote) { this.idQuote = idQuote; }

    public String getTitleQuote() { return titleQuote; }
    public void setTitleQuote(String titleQuote) { this.titleQuote = titleQuote; }

    public String getQuote() { return quote; }
    public void setQuote(String quote) { this.quote = quote; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    // --- equals & hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Quote)) return false;
        Quote quote1 = (Quote) o;
        return Objects.equals(idQuote, quote1.idQuote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idQuote);
    }

    // --- toString ---
    @Override
    public String toString() {
        return "Quote{" +
                "idQuote=" + idQuote +
                ", titleQuote='" + titleQuote + '\'' +
                ", quote='" + quote + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
