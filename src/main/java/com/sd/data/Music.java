package com.sd.data;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "music")
public class Music {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_music")
    private Long idMusic;

    @Column(name = "title_music", nullable = false)
    private String titleMusic;

    @Column(nullable = false)
    private String music;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    // --- Constructeurs ---
    public Music() {}

    public Music(String titleMusic, String music) {
        this.titleMusic = titleMusic;
        this.music = music;
    }

    // --- Callbacks JPA ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---
    public Long getIdMusic() { return idMusic; }
    public void setIdMusic(Long idMusic) { this.idMusic = idMusic; }

    public String getTitleMusic() { return titleMusic; }
    public void setTitleMusic(String titleMusic) { this.titleMusic = titleMusic; }

    public String getMusic() { return music; }
    public void setMusic(String music) { this.music = music; }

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
        if (!(o instanceof Music)) return false;
        Music music1 = (Music) o;
        return Objects.equals(idMusic, music1.idMusic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMusic);
    }

    // --- toString ---
    @Override
    public String toString() {
        return "Music{" +
                "idMusic=" + idMusic +
                ", titleMusic='" + titleMusic + '\'' +
                ", music='" + music + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                '}';
    }
}

