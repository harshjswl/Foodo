package com.foodo.backend.Service;



import com.foodo.backend.dtos.LoginRequest;
import com.foodo.backend.dtos.RegisterRequest;
import com.foodo.backend.dtos.TokenPair;
import com.foodo.backend.model.User;
import com.foodo.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;



    @Transactional
    public TokenPair registerUser(RegisterRequest request) throws IllegalArgumentException {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use.");
        }
        if (userRepository.existsByNumber(request.getNumber())) {
            throw new IllegalArgumentException("Number is already in use.");
        }
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .number(request.getNumber())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole() != null ? request.getRole() : com.foodo.backend.model.Role.User)
                .build();
        userRepository.save(user);
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        return jwtService.generateTokenPair(authentication);
    }


// 🔹 New Login method
    public TokenPair login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmailOrNumber())
                .orElseGet(() -> userRepository.findByNumber(request.getEmailOrNumber())
                        .orElseThrow(() -> new IllegalArgumentException("Invalid email/number or password.")));
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), request.getPassword())
        );
        return jwtService.generateTokenPair(authentication);

    }

}