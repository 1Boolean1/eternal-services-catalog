package com.forever.ritual.controllers;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/services")
public class ServicesController {

    @Cacheable("servicesCache")
    @GetMapping
    public String servicesPage(Model model) {
        model.addAttribute("title", "Услуги - Ритуальная служба «Вечность»");
        return "services";
    }

    @Cacheable("servicesCache")
    @GetMapping("/funeral-organization")
    public String funeralOrganizationPage(Model model) {
        model.addAttribute("title", "Организация похорон - Ритуальная служба «Вечность»");
        return "funeral-organization";
    }

    @Cacheable("servicesCache")
    @GetMapping("/transportation")
    public String transportationPage(Model model) {
        model.addAttribute("title", "Транспортные услуги - Ритуальная служба «Вечность»");
        return "transportation";
    }

    @Cacheable("servicesCache")
    @GetMapping("/grave-improvement")
    public String graveImprovementPage(Model model) {
        model.addAttribute("title", "Благоустройство мест захоронения - Ритуальная служба «Вечность»");
        return "grave-improvement";
    }
}
