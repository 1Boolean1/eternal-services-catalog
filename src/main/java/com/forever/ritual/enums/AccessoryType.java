package com.forever.ritual.enums;

public enum AccessoryType {
    GROB("Гроб"),
    URN("Урна"),
    VENOK("Венок"),
    FLOWERS("Цветы"),
    CROSS("Крест"),
    SIGN("Табличка"),
    CLOTHES("Одежда"),
    ANOTHER("Другое");


    private final String displayName;

    AccessoryType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
