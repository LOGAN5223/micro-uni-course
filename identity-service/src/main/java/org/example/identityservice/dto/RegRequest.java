package org.example.identityservice.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record RegRequest(
        String username,
        String password,
        String email,
        String firstName,
        String lastName
) {
    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getEmail() {
        return this.email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName(){
        return this.lastName;
    }

}
