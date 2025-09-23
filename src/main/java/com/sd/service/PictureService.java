package com.sd.service;

import com.sd.data.Picture;
import com.sd.repository.PictureRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PictureService {

    private final PictureRepository repository;

    public PictureService(PictureRepository repository) {
        this.repository = repository;
    }

    public Picture addPicture(Picture picture) {
        picture.setCreatedAt(LocalDateTime.now());
        return repository.save(picture);
    }

    public Picture updatePicture(Long id, Picture picture) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setPictureTitle(picture.getPictureTitle());
                    existing.setPicture(picture.getPicture());
                    existing.setDescription(picture.getDescription());
                    existing.setLink(picture.getLink());
                    existing.setPrice(picture.getPrice());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Picture not found"));
    }

    public void deletePicture(Long id) {
        repository.deleteById(id);
    }

    public Optional<Picture> getPictureById(Long id) {
        return repository.findById(id);
    }

    public List<Picture> getAllPictures() {
        return repository.findAll();
    }

    public boolean existsByPicture(String picture) {
        return repository.existsByPicture(picture);
    }
}
