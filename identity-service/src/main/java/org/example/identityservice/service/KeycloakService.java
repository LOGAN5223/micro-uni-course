package org.example.identityservice.service;

import org.example.identityservice.repository.IdentityProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class KeycloakService implements IdentityProviderService {

    @Autowired
    private final RestTemplate restTemplate = new RestTemplate();

    private final WebClient webClient;
    @Autowired
    private ReactiveClientRegistrationRepository clientRegistrationRepository;

    @Autowired
    public KeycloakService(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<Map<String, Object>> getToken(String login, String password) {
        return clientRegistrationRepository.findByRegistrationId("keycloak")
                .flatMap(clientRegistration -> webClient.post()

                        .uri(clientRegistration.getProviderDetails().getTokenUri())

                        .body(BodyInserters.fromFormData(OAuth2ParameterNames.GRANT_TYPE,
                                        clientRegistration.getAuthorizationGrantType().getValue())
                                .with(OAuth2ParameterNames.CLIENT_ID,
                                        clientRegistration.getClientId())
                                .with(OAuth2ParameterNames.CLIENT_SECRET,
                                        clientRegistration.getClientSecret())
                                .with(OAuth2ParameterNames.USERNAME, login)
                                .with(OAuth2ParameterNames.PASSWORD, password))
                        .retrieve()
                        .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                        .onErrorResume(WebClientResponseException.class, e -> Mono.error(
                                new ResponseStatusException(e.getStatusCode(), e.getResponseBodyAsString()))));
    }

    public String getAdminAccessToken() {
        String url = "http://localhost:8080/realms/master/protocol/openid-connect/token";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        LinkedMultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "admin-cli");
        body.add("username", "admin");
        body.add("password", "admin");

        HttpEntity<LinkedMultiValueMap<String, String>> request = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return (String) response.getBody().get("access_token");
    }

    public String createUser(String username, String password, String email, String firstName, String lastName) {
        String accessToken = getAdminAccessToken();
        String url = "http://localhost:8080/admin/realms/micro-uni-course/users";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> user = new HashMap<>();
        user.put("username", username);
        user.put("email", email);
        user.put("firstName", firstName);
        user.put("lastName", lastName);
        user.put("emailVerified", true);
        user.put("enabled", true);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(user, headers);
        String userId = (restTemplate.postForEntity(url, request, String.class)).getHeaders().get("Location").get(0).toString().split("/")[7];
        setPasswordForUser(userId, password);
        assignRoleToUser(userId);
        return "created user with name " + username;
    }

    public void setPasswordForUser(String userId, String newPassword) {
        String accessToken = getAdminAccessToken();
        String url = "http://localhost:8080/admin/realms/micro-uni-course/users/" + userId + "/reset-password";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> passwordData = new HashMap<>();
        passwordData.put("type", "password");
        passwordData.put("temporary", false);
        passwordData.put("value", newPassword);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(passwordData, headers);
        restTemplate.put(url, request);
    }

    public void assignRoleToUser(String userId) {
        String accessToken = getAdminAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String clientRoleUrl = "http://localhost:8080/admin/realms/micro-uni-course/users/" + userId + "/role-mappings/realm";

        Map<String, Object> roleToAssign = new HashMap<>();
        roleToAssign.put("id", "7015b144-5773-47a6-82cd-ed43db79a1a3");
        roleToAssign.put("name", "ROLE_USER");

        HttpEntity<Object> assignRoleRequest = new HttpEntity<>(Collections.singletonList(roleToAssign), headers);
        restTemplate.postForEntity(clientRoleUrl, assignRoleRequest, String.class);
        System.out.println("Роль ROLE_USER успешно назначена пользователю с ID: " + userId);
    }

}
