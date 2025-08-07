package com.forever.ritual.controllers;

import com.forever.ritual.model.ContactForm;
import com.forever.ritual.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ContactFormController {

    @Autowired
    private EmailService emailService;

    @Cacheable("servicesCache")
    @ResponseBody
    @PostMapping("/submit-form")
    public String handleFormSubmission(@RequestBody @Valid ContactForm contactForm) {
        String subject = "Новое сообщение от " + contactForm.getName();
        String text = "Имя: " + contactForm.getName() + "\n"
                + "Телефон: " + contactForm.getPhone() + "\n"
                + "Email: " + contactForm.getEmail() + "\n"
                + "Сообщение: " + contactForm.getMessage();

        // Отправляем email
        emailService.sendEmail("ritualluban@gmail.com", subject, text);

        return "Сообщение успешно отправлено! Мы ответим вам в ближайшее время!";
    }
}
