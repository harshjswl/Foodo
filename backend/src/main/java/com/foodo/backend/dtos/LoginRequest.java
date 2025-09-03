package com.foodo.backend.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    @NotBlank(message = "Email or Number is required.")
    private String emailOrNumber;

    @NotBlank(message = "Password is required.")
    private String password;
}
