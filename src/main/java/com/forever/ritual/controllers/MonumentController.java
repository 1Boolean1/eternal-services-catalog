package com.forever.ritual.controllers;

import com.forever.ritual.model.Monument;
import com.forever.ritual.service.MonumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MonumentController {

    @Autowired
    private MonumentService monumentService;

    @Cacheable("servicesCache")
    @GetMapping("/services/monuments")
    public String monumentsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size,
            @RequestParam(defaultValue = "title-asc", required = false) String sort,
            Model model) {

        Page<Monument> monuments = switch (sort) {
            case "title-asc" -> monumentService.getMonumentsSortedByTitleAsc(page, size);
            case "title-desc" -> monumentService.getMonumentsSortedByTitleDesc(page, size);
            case "price-asc" -> monumentService.getMonumentsSortedByPriceAsc(page, size);
            case "price-desc" -> monumentService.getMonumentsSortedByPriceDesc(page, size);
            default -> monumentService.getMonuments(page, size);
        };

        model.addAttribute("monuments", monuments.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", monuments.getTotalPages());
        model.addAttribute("sort", sort); // Передаём текущий тип сортировки в шаблон
        return "monuments";
    }
}
