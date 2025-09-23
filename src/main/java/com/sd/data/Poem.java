package com.sd.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "poems")
public class Poem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_poem")
    private Long idPoem;

    @NotBlank
    @Column(name = "titlePoem", nullable = false)
    private String titlePoem;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String poem;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    // 🔗 Relation avec Category (plusieurs poèmes pour une catégorie)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_category", nullable = false)
    private Category category;

    // --- Constructeurs ---
    public Poem() {}

    public Poem(String titlePoem, String poem, Category category) {
        this.titlePoem = titlePoem;
        this.poem = poem;
        this.category = category;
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
    public Long getIdPoem() { return idPoem; }
    public void setIdPoem(Long idPoem) { this.idPoem = idPoem; }

    public String getTitlePoem() { return titlePoem; }
    public void setTitlePoem(String titlePoem) { this.titlePoem = titlePoem; }

    public String getPoem() { return poem; }
    public void setPoem(String poem) { this.poem = poem; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    // --- equals & hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Poem)) return false;
        Poem poem = (Poem) o;
        return Objects.equals(idPoem, poem.idPoem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPoem);
    }

    // --- toString ---
    @Override
    public String toString() {
        return "Poem{" +
                "idPoem=" + idPoem +
                ", titlePoem='" + titlePoem + '\'' +
                ", poem='" + poem + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                ", categoryId=" + (category != null ? category.getIdCategory() : null) +
                '}';
    }
}
