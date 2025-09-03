package com.foodo.backend.dtos;

import com.foodo.backend.model.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "First name is required.")
    private String firstName;

    @NotBlank(message = "Last name is required.")
    private String lastName;

    @NotBlank(message = "Number is required.")
    @Size(min = 10,max=10,message = "Enter correct number.")
    private String number;

    @NotBlank(message = "Email is required.")
    @Email
    private String email;

    @Size(min=3,message = "Password must be at least 3 characters")
    @NotBlank(message = "Password is required.")
    private  String password;

    private Role role;
}
