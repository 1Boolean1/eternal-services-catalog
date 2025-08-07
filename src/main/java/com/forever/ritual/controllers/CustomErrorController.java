
package com.forever.ritual.controllers;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CustomErrorController implements ErrorController {

    @Cacheable("servicesCache")
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        
        if (statusCode != null && statusCode == 404) {
            model.addAttribute("title", "Страница не найдена");
            return "error-404";
        }
        
        model.addAttribute("title", "Произошла ошибка");
        return "error";
    }
}
