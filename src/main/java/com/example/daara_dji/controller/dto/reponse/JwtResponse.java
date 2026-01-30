package com.example.daara_dji.controller.dto.reponse;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String email;
    private List<String> roles;
}
