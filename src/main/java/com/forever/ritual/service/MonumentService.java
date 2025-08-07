package com.forever.ritual.service;

import com.forever.ritual.model.Monument;
import com.forever.ritual.repository.MonumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class MonumentService {

    @Autowired
    private MonumentRepository monumentRepository;

    // Получить все памятники с пагинацией
    public Page<Monument> getMonuments(int page, int size) {
        return monumentRepository.findAll(PageRequest.of(page, size));
    }

    // Сортировка по алфавиту (A-Z)
    public Page<Monument> getMonumentsSortedByTitleAsc(int page, int size) {
        return monumentRepository.findAllByOrderByTitleAsc(PageRequest.of(page, size));
    }

    // Сортировка по алфавиту (Z-A)
    public Page<Monument> getMonumentsSortedByTitleDesc(int page, int size) {
        return monumentRepository.findAllByOrderByTitleDesc(PageRequest.of(page, size));
    }

    // Сортировка по цене (от меньшей к большей)
    public Page<Monument> getMonumentsSortedByPriceAsc(int page, int size) {
        return monumentRepository.findAllByOrderByPriceAsc(PageRequest.of(page, size));
    }

    // Сортировка по цене (от большей к меньшей)
    public Page<Monument> getMonumentsSortedByPriceDesc(int page, int size) {
        return monumentRepository.findAllByOrderByPriceDesc(PageRequest.of(page, size));
    }
}
