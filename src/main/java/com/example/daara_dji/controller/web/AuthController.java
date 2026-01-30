package com.example.daara_dji.controller.web;

import com.example.daara_dji.controller.dto.reponse.JwtResponse;
import com.example.daara_dji.controller.dto.request.LoginRequest;
import com.example.daara_dji.security.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    @Operation(summary = "Se connecter avec un email et un mot de passe")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest){
       //Verifier email et mdp
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        //Pour generer du token jwt
        String jwt = jwtUtils.generateToken(loginRequest.getEmail());

        //Recuperer les roles
        List<String> roles = authentication.getAuthorities().stream().map(item->item.getAuthority())
                .collect(Collectors.toList());

        return ResponseEntity.ok(new JwtResponse(jwt, loginRequest.getEmail(), roles));
    }

}
