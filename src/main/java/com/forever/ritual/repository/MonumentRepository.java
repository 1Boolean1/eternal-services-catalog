package com.forever.ritual.repository;

import com.forever.ritual.model.Monument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonumentRepository extends JpaRepository<Monument, Long> {

    // Сортировка по алфавиту (A-Z)
    Page<Monument> findAllByOrderByTitleAsc(Pageable pageable);

    // Сортировка по алфавиту (Z-A)
    Page<Monument> findAllByOrderByTitleDesc(Pageable pageable);

    // Сортировка по цене (от меньшей к большей)
    Page<Monument> findAllByOrderByPriceAsc(Pageable pageable);

    // Сортировка по цене (от большей к меньшей)
    Page<Monument> findAllByOrderByPriceDesc(Pageable pageable);
}