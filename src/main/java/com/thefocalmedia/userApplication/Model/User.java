package com.thefocalmedia.userApplication.Model;


import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

        // Public ID: random and hard to guess
    @Column(unique = true, updatable = false)
    private UUID publicId = UUID.randomUUID();

    @Column(nullable = false, unique = true)
    private String email;

    // names
     @Column(nullable = false)
    private String name;

    // Hashed, never plain text
    @Column(nullable = false)
    private String password;

        // Set once, when the user is first saved
    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

    // Refreshed every time the user is updated
    @UpdateTimestamp
    private Instant updatedAt;
}

