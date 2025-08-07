package com.forever.ritual.model;

import com.forever.ritual.enums.AccessoryType;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Accessory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AccessoryType type;
    private String title;
    private String subtitle;
    private String imageUrl;
    private String features;
    private double price;
}
