package com.foodo.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "first-name", // Corrected from first_name to first-name
            nullable = false
    )
    private String firstName;

    @Column(
            name = "last-name", // Corrected from last_name to last-name
            nullable = false
    )
    private String lastName;


    @Column(
            name = "number",
            nullable = false,
            unique = true
    )
    private String number;

    @Column(
            name = "email",
            unique = true,
            nullable = false
    )
    private String email;

    @Column(
            nullable = false
    )
    private String password;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false) // Good practice to ensure role is never null
    private Role role;


}
