package org.example.identityservice.repository;

import reactor.core.publisher.Mono;

import java.util.Map;

public interface IdentityProviderService {

    Mono<Map<String, Object>> getToken(String login, String password);

}