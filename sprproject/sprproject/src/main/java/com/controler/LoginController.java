package com.controler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.entity.LoginEntity;
import com.repository.LogRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.validation.Valid;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class LoginController {

    @Autowired
    private LogRepo repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody LoginEntity data) {

        if (repo.findByUsername(data.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "username exists"));
        }

        if (repo.findByEmail(data.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "email exists"));
        }

        data.setPassword(passwordEncoder.encode(data.getPassword()));
        LoginEntity saved = repo.save(data);

        return ResponseEntity.ok(
                Map.of("message", "signup_success", "userId", saved.getId())
        );
    }
}
