package com.sd.controller;

import com.sd.data.Picture;
import com.sd.service.PictureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pictures")
public class PictureController {

    private final PictureService service;

    public PictureController(PictureService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Picture> addPicture(@RequestBody Picture picture) {
        return ResponseEntity.ok(service.addPicture(picture));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Picture> updatePicture(@PathVariable Long id, @RequestBody Picture picture) {
        return ResponseEntity.ok(service.updatePicture(id, picture));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePicture(@PathVariable Long id) {
        service.deletePicture(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Picture> getPictureById(@PathVariable Long id) {
        return service.getPictureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Picture> getAllPictures() {
        return service.getAllPictures();
    }
}
