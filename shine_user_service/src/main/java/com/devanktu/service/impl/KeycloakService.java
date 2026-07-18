package com.devanktu.service.impl;

import com.devanktu.domain.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class KeycloakService {

    private static final String KEYCLOAK_BASE_URL = "http://localhost:8180";
    private static final String KEYCLOAK_ADMIN_API = KEYCLOAK_BASE_URL + "/admin/realms/master/users";

    private static final String TOKEN_URL = KEYCLOAK_BASE_URL + "/realms/master/protocol/openid-connect/token";

    private static final String CLIENT_ID = "salon-booking-client";
    private static final String CLIENT_SECRET = "InzeIAzrKuWuP9nJE3z997sL5Xh1APaN";
    private static final String GRANT_TYPE = "password";
    private static final String scope = "openid profile email";
    private static final String username = "zosh";
    private static final String password = "admin";
    private static final String clientId = "61d75cee-f32b-40a8-9bc8-f302b9ea3594";

    private final RestTemplate restTemplate;

    public KeycloakService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void createUser(SignupDto signupDto) throws Exception{

        String ACCESS_TOKEN = getAdminAccessToken(username, password, GRANT_TYPE, null).getAccessToken();

        Credential credential = new Credential();
        credential.setTemporary(false);
        credential.setType("password");
        credential.setValue(signupDto.getPassword());

        UserRequest userRequest = new UserRequest();
        userRequest.setUsername(signupDto.getUsername());
        userRequest.setEmail(signupDto.getEmail());
        userRequest.setEnabled(true);
        userRequest.setLastName(signupDto.getFullName());
        userRequest.getCredentials().add(credential);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(ACCESS_TOKEN);

        HttpEntity<UserRequest> requestEntity = new HttpEntity<>(userRequest, headers);

        ResponseEntity<String> response = this.restTemplate
                .exchange(KEYCLOAK_ADMIN_API, HttpMethod.POST, requestEntity, String.class);

        if (response.getStatusCode() == HttpStatus.CREATED) {
            System.out.println("User created successfully");

            KeycloakUserDto user = this.fetchFirstUserByUsername(signupDto.getUsername(), ACCESS_TOKEN);

            KeycloakRole role = this.getRoleByName(clientId, ACCESS_TOKEN, signupDto.getRole().toString());

            List<KeycloakRole> roles = new ArrayList<>();
            roles.add(role);

            assignRoleToUser(user.getId(), clientId, roles, ACCESS_TOKEN);
        } else {
            System.out.println("User creation failed");
            throw new Exception(response.getBody());
        }
    }

    public TokenResponse getAdminAccessToken(String username, String password, String grantType, String refreshToken) throws Exception {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
        requestBody.add("grant_type", GRANT_TYPE);
        requestBody.add("username", username);
        requestBody.add("password", password);
        requestBody.add("refresh_token", refreshToken);
        requestBody.add("client_id", CLIENT_ID);
        requestBody.add("client_secret", CLIENT_SECRET);
        requestBody.add("scope", scope);

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

//        restTemplate.postForEntity(TOKEN_URL, requestEntity, TokenResponse.class);

        ResponseEntity<TokenResponse> response =
                this.restTemplate.exchange(TOKEN_URL, HttpMethod.POST, requestEntity, TokenResponse.class);
                //restTemplate.postForEntity(TOKEN_URL, requestEntity, TokenResponse.class);

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null){
            return response.getBody();
        }
        throw new Exception("Failed to obtain access token");
    }

    public KeycloakRole getRoleByName(String clientId, String token, String role) {
        String url = KEYCLOAK_BASE_URL + "/admin/realms/master/clients/" + clientId + "/roles/" + role;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<KeycloakRole> response = this.restTemplate
                .exchange(url, HttpMethod.GET, requestEntity, KeycloakRole.class);

        return response.getBody();
    }

    public KeycloakUserDto fetchFirstUserByUsername(String username, String token) throws Exception {
        String url = KEYCLOAK_BASE_URL + "/admin/realms/master/users?username=" + username;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<KeycloakUserDto[]> response = this.restTemplate
                .exchange(url, HttpMethod.GET, requestEntity, KeycloakUserDto[].class);

        KeycloakUserDto[] users = response.getBody();
        if (users!=null && users.length>0){
            return users[0];
        }
        throw new Exception("User not found with username " + username);
    }

    public void assignRoleToUser(String userId, String clientId, List<KeycloakRole> roles, String token) throws Exception {
        String url = KEYCLOAK_BASE_URL + "/admin/realms/master/users/" + userId + "/role-mappings/clients/" + clientId;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<List<KeycloakRole>> requestEntity = new HttpEntity<>(roles, headers);

        try{
            ResponseEntity<String> response = this.restTemplate
                    .exchange(url, HttpMethod.POST, requestEntity, String.class);
        } catch (Exception e) {
            throw new Exception("Failed to assign new role " + e.getMessage());
        }
    }

    public KeycloakUserDto fetchUserProfileByJwt(String token) throws Exception {
        String url = KEYCLOAK_BASE_URL + "/realms/master/protocol/openid-connect/userinfo";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        try{
            ResponseEntity<KeycloakUserDto> response = this.restTemplate
                    .exchange(url, HttpMethod.GET, requestEntity, KeycloakUserDto.class);

            return response.getBody();

        } catch (Exception e) {
            throw new Exception("Failed to get user info" + e.getMessage());
        }
    }

}
