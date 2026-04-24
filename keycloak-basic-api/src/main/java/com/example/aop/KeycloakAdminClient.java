package com.example.aop;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Component
public class KeycloakAdminClient {

    private final String baseUrl = "http://localhost:8081";
    private final String realm = "demo";

    public String getAdminToken() {

        RestTemplate rest = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        String body = "client_id=admin-cli" +
                "&grant_type=password" +
                "&username=admin" +
                "&password=admin";

        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        Map response = rest.postForObject(
                baseUrl + "/realms/master/protocol/openid-connect/token",
                entity,
                Map.class
        );

        return (String) response.get("access_token");
    }

    public void createUser(String userId, String username, String email, String password,String firstname, String lastname) {

        String token = getAdminToken();

        RestTemplate rest = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> user = new HashMap<>();
        user.put("id", userId); // 👈 SAME ID
        user.put("username", username);
        user.put("email", email);
        user.put("firstName",firstname);
        user.put("lastName",lastname);
        user.put("enabled", true);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(user, headers);

        rest.postForEntity(
                baseUrl + "/admin/realms/" + realm + "/users",
                entity,
                String.class
        );

        // 🔑 Set password
//        Map<String, Object> cred = new HashMap<>();
//        cred.put("type", "password");
//        cred.put("value", password);
//        cred.put("temporary", false);
//
//        HttpEntity<Map<String, Object>> credEntity = new HttpEntity<>(cred, headers);
//
//        rest.put(
//                baseUrl + "/admin/realms/" + realm + "/users/" + userId + "/reset-password",
//                credEntity
//        );
    }
}