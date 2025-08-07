
package com.forever.ritual.controllers;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/not-found")
public class NotFoundController {
    @Cacheable("servicesCache")
    @GetMapping
    public String contactPage(Model model) {
        model.addAttribute("title", "Страница в разработке");
        return "not-found";
    }
}
