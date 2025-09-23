package com.sd.service;

import com.sd.data.Poem;
import com.sd.repository.PoemRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PoemService {

    private final PoemRepository repository;

    public PoemService(PoemRepository repository) {
        this.repository = repository;
    }

    public Poem addPoem(Poem poem) {
        poem.setCreatedAt(LocalDateTime.now());
        return repository.save(poem);
    }

    public Poem updatePoem(Long id, Poem poem) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setTitlePoem(poem.getTitlePoem());
                    existing.setPoem(poem.getPoem());
                    existing.setCategory(poem.getCategory());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Poem not found"));
    }

    public void deletePoem(Long id) {
        repository.deleteById(id);
    }

    public Optional<Poem> getPoemById(Long id) {
        return repository.findById(id);
    }

    public List<Poem> getAllPoems(Long idCategory) {
        if (idCategory != null && idCategory > 0) {
            return repository.findByCategoryIdCategory(idCategory);
        } else {
            return repository.findAll();
        }
    }
}
