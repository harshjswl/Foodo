package com.foodo.backend.Service;

import com.foodo.backend.model.User;
import com.foodo.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService  implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String emailOrNumber) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(emailOrNumber)
                .orElseGet(() -> userRepository.findByNumber(emailOrNumber)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found")));
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail()) // email as username
                .password(user.getPassword())
                .authorities(user.getRole().name())
                .build();
    }
}
