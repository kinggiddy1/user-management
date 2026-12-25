package com.thefocalmedia.userApplication.Service;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.thefocalmedia.userApplication.Dto.AuthRequest;
import com.thefocalmedia.userApplication.Dto.RegisterRequest;
import com.thefocalmedia.userApplication.Model.User;
import com.thefocalmedia.userApplication.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import java.util.LinkedHashMap;
import org.springframework.data.domain.Sort;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository users;
    private final PasswordEncoder passwords;
    private final JwtEncoder jwt;

       public Map<String, Object> register(RegisterRequest request) { // changed
        String email = request.email().toLowerCase();
        if (users.findByEmail(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        User user = new User();
        user.setName(request.name()); // new
        user.setEmail(email);
        user.setPassword(passwords.encode(request.password()));
        User saved = users.save(user);

        // Only safe values, never the password
        return Map.of("id", saved.getPublicId(), "name", saved.getName(), "email", saved.getEmail());
    }

    // Returns a token that lasts 1 hour
    public String login(AuthRequest request) {
        User user = users.findByEmail(request.email().toLowerCase())
                .filter(u -> passwords.matches(request.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        Instant now = Instant.now();
            JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(user.getPublicId().toString())   // the GUID as "sub"
                .claim("email", user.getEmail())          // extra data
                .issuedAt(now)
                .expiresAt(now.plusSeconds(3600))
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return jwt.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

            // All users, without their passwords
        public List<Map<String, Object>> list() {
        return users.findAll(Sort.by("id")).stream()
                .map(u -> {
                    Map<String, Object> row = new LinkedHashMap<>(); // keeps order
                    row.put("id", u.getId());
                    row.put("name", u.getName());
                    row.put("email", u.getEmail());
                    row.put("createdAt", u.getCreatedAt());
                    return row;
                })
                .toList();
    }
}