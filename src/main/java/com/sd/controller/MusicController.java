package com.sd.controller;

import com.sd.data.Music;
import com.sd.service.MusicService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/music")
public class MusicController {

    private final MusicService service;

    public MusicController(MusicService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Music> create(@RequestBody Music music) {
        return ResponseEntity.ok(service.addMusic(music));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Music> update(@PathVariable Long id, @RequestBody Music music) {
        return ResponseEntity.ok(service.updateMusic(id, music));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteMusic(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Music> getById(@PathVariable Long id) {
        return service.getMusicById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Music>> getAll() {
        return ResponseEntity.ok(service.getAllMusic());
    }
}
