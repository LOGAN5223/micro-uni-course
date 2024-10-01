package org.example.identityservice.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record AuthRequest(
    String email,
    String password
) {
    public String getUsername() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }
}
