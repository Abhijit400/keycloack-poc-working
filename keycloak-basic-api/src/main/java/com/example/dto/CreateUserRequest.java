package com.example.dto;

import lombok.*;

@Data
@NoArgsConstructor
@Getter
@Setter
public class CreateUserRequest {
    public String username;
    public String email;
    public String password;
    public String firstName;
    public String lastName;
}