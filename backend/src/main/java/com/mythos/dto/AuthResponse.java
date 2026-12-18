package com.mythos.dto;

import com.mythos.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private String token;
}
