package com.forever.ritual.controllers;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/about")
public class AboutController {

    @Cacheable("servicesCache")
    @GetMapping
    public String aboutPage(Model model) {
        model.addAttribute("title");
        return "about";
    }
}
