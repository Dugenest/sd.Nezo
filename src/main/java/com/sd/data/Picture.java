package com.sd.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "pictures")
public class Picture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_picture")
    private Long idPicture;

    @NotBlank
    @Column(name = "pictureTitle", nullable = false)
    private String pictureTitle;

    @NotBlank
    @Column(nullable = false)
    private String picture;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column
    private String link;

    @Column(name = "price")
    private Integer price;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    // --- Constructeurs ---
    public Picture() {}

    public Picture(String pictureTitle, String picture, String description, String link, Integer price) {
        this.pictureTitle = pictureTitle;
        this.picture = picture;
        this.description = description;
        this.link = link;
        this.price = price;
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
    public Long getIdPicture() { return idPicture; }
    public void setIdPicture(Long idPicture) { this.idPicture = idPicture; }

    public String getPictureTitle() { return pictureTitle; }
    public void setPictureTitle(String pictureTitle) { this.pictureTitle = pictureTitle; }

    public String getPicture() { return picture; }
    public void setPicture(String picture) { this.picture = picture; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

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
        if (!(o instanceof Picture)) return false;
        Picture picture = (Picture) o;
        return Objects.equals(idPicture, picture.idPicture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPicture);
    }

    // --- toString ---
    @Override
    public String toString() {
        return "Picture{" +
                "idPicture=" + idPicture +
                ", pictureTitle='" + pictureTitle + '\'' +
                ", price=" + price +
                ", picture='" + picture + '\'' +
                ", description='" + description + '\'' +
                ", link='" + link + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
