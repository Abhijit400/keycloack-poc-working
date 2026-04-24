package com.example.service;

import com.example.aop.KeycloakAdminClient;
import com.example.dto.CreateUserRequest;
import com.example.entity.AppUser;
import com.example.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repo;
    private final KeycloakAdminClient kc;

    public UserService(UserRepository repo, KeycloakAdminClient kc) {
        this.repo = repo;
        this.kc = kc;
    }

    public AppUser createUser(CreateUserRequest req) {
        try {

            // 🔥 Step 1: Generate ID
            String userId = UUID.randomUUID().toString();

            // 🔥 Step 2: Create in Keycloak
            kc.createUser(userId, req.getUsername(), req.getEmail(), req.password,req.getFirstName(),req.getLastName());

            // 🔥 Step 3: Save in DB

            AppUser user = new AppUser();
            user.setKeyCloakId(userId);
            user.setUsername(req.getUsername());
            user.setEmail(req.getEmail());
            user.setFirstName(req.getFirstName());
            user.setLastName(req.getLastName());
            return repo.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}