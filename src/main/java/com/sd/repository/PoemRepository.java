package com.sd.repository;

import com.sd.data.Poem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PoemRepository extends JpaRepository<Poem, Long> {
    List<Poem> findByCategoryIdCategory(Long idCategory);
}
