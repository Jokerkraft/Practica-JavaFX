package com.example.demofx.model;

public enum Role {
    ADMIN,
    CLIENT;

    public static Role from(String raw) {
        return raw == null || raw.isBlank() ? CLIENT : Role.valueOf(raw.trim().toUpperCase());
    }
}
