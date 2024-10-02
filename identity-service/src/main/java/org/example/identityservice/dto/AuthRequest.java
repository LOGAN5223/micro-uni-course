package org.example.identityservice.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record AuthRequest(
        String username,
        String password
) {
    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}
