package com.prueba.pruebaDes.controller;

import com.prueba.pruebaDes.DTO.LoginDTO;
import com.prueba.pruebaDes.config.security.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class Auth {
    @Autowired
    private JWTService jwt;



    @PostMapping
    public ResponseEntity<String> login(@RequestBody LoginDTO data) {
        String token = jwt.generateToken(data.getUsername());
        return ResponseEntity.ok(token);
    }
}
