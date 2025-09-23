package com.sd.service;

import com.sd.data.Music;
import com.sd.repository.MusicRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MusicService {

    private final MusicRepository repository;

    public MusicService(MusicRepository repository) {
        this.repository = repository;
    }

    public Music addMusic(Music music) {
        music.setCreatedAt(LocalDateTime.now());
        return repository.save(music);
    }

    public Music updateMusic(Long id, Music music) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setTitleMusic(music.getTitleMusic());
                    existing.setMusic(music.getMusic());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Music not found"));
    }

    public void deleteMusic(Long id) {
        repository.deleteById(id);
    }

    public Optional<Music> getMusicById(Long id) {
        return repository.findById(id);
    }

    public List<Music> getAllMusic() {
        return repository.findAll();
    }
}
