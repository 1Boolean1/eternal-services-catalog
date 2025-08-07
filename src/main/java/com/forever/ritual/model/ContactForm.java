package com.forever.ritual.model;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class ContactForm {
    private String name;
    private String phone;
    @Email(message = "Invalid email")
    private String email;
    private String message;
}
