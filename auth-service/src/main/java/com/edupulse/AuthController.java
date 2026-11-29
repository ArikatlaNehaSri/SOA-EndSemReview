
package com.edupulse;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Value("${EDUPULSE_JWT_SECRET:local-dev-secret-change-this-to-a-long-random-secret-key-2026}")
    private String secret;

    @Value("${EDUPULSE_ADMIN_USERNAME:admin@edupulse.local}")
    private String adminUser;

    @Value("${EDUPULSE_ADMIN_PASSWORD:ChangeMe123!}")
    private String adminPassword;

    private static final String FACULTY_USER = "faculty@edupulse.local";
    private static final String FACULTY_PASSWORD = "Faculty123!";

    private static final String STUDENT_USER = "student@edupulse.local";
    private static final String STUDENT_PASSWORD = "Student123!";

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {

        String role;

        if (request.username() == null || request.password() == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        if (request.username().equals(adminUser)
                && request.password().equals(adminPassword)) {
            role = "ADMIN";
        }
        else if (request.username().equals(FACULTY_USER)
                && request.password().equals(FACULTY_PASSWORD)) {
            role = "FACULTY";
        }
        else if (request.username().equals(STUDENT_USER)
                && request.password().equals(STUDENT_PASSWORD)) {
            role = "STUDENT";
        }
        else {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        SecretKey key = Keys.hmacShaKeyFor(
            secret.getBytes(StandardCharsets.UTF_8));

        Instant now = Instant.now();

        String token = Jwts.builder()
                .subject(request.username())
                .claim("role", role)
                .claim("studentCode",
                    role.equals("STUDENT") ? "KLU2028001" : null)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(3600)))
                .signWith(key)
                .compact();

        return Map.of(
            "accessToken", token,
            "tokenType", "Bearer",
            "expiresIn", 3600,
            "user", Map.of(
                "username", request.username(),
                "role", role
            )
        );
    }

    public record LoginRequest(String username, String password) {
    }
}
