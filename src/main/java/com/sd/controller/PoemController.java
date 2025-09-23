package com.sd.controller;

import com.sd.data.Poem;
import com.sd.service.PoemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/poems")
public class PoemController {

    private final PoemService service;

    public PoemController(PoemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Poem> addPoem(@RequestBody Poem poem) {
        return ResponseEntity.ok(service.addPoem(poem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Poem> updatePoem(@PathVariable Long id, @RequestBody Poem poem) {
        return ResponseEntity.ok(service.updatePoem(id, poem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoem(@PathVariable Long id) {
        service.deletePoem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poem> getPoemById(@PathVariable Long id) {
        return service.getPoemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Poem> getAllPoems(@RequestParam(required = false) Long idCategory) {
        return service.getAllPoems(idCategory);
    }
}
