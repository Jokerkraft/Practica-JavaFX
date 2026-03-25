package com.example.demofx.model;

import java.time.LocalDateTime;

public class User {
    private final String fullName;
    private final String email;
    private final String username;
    private final String passwordHash;
    private final Role role;
    private final LocalDateTime createdAt;

    private User(Builder builder) {
        this.fullName = builder.fullName;
        this.email = builder.email;
        this.username = builder.username;
        this.passwordHash = builder.passwordHash;
        this.role = builder.role;
        this.createdAt = builder.createdAt;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getDisplaySummary() {
        return fullName + " (" + username + " | " + role + ")";
    }

    public static class Builder {
        private String fullName;
        private String email;
        private String username;
        private String passwordHash;
        private Role role = Role.CLIENT;
        private LocalDateTime createdAt = LocalDateTime.now();

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder passwordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
