package com.forever.ritual.controllers;

import com.forever.ritual.model.Accessory;
import com.forever.ritual.service.AccessoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccessoryController {

    @Autowired
    private AccessoryService accessoryService;

    @Cacheable("servicesCache")
    @GetMapping("/services/funeral-accesories")
    public String getCatalog(
            @RequestParam(defaultValue = "Все товары") String filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size,
            Model model) {

        Page<Accessory> accessories = accessoryService.getAccessoriesByFilter(filter, page, size);
        model.addAttribute("accessories", accessories.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", accessories.getTotalPages());
        model.addAttribute("filter", filter);

        return "funeral-accesories"; // Имя вашего Thymeleaf шаблона
    }
}
