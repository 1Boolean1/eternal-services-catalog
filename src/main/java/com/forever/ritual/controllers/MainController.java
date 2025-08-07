
package com.forever.ritual.controllers;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Cacheable("servicesCache")
    @GetMapping("/main")
    public String mainPage(Model model) {
        model.addAttribute("title", "Ritual Services");
        return "index";
    }
}
