package org.example.itkspringmvc.security;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.repository.UserRepository;
import org.example.itkspringmvc.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/login")
@RequiredArgsConstructor
public class SecurityController {
    private final AuthenticationManager authenticationManager;
    private final JWTUtils jwtUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
            userRepository.findByUserName(authentication.getName()).ifPresent(userEntity -> {
                if (userEntity.getFailedAttempts() > 0) {
                    userEntity.setFailedAttempts(0);
                    userRepository.save(userEntity);
                }
            });
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtils.generateToken(userDetails);
            String refreshToken = jwtUtils.generateRefreshToken(new HashMap<>(), userDetails);
            return ResponseEntity.ok(new LoginResponse(token, refreshToken));
        } catch (BadCredentialsException e) {
            userRepository.findByUserName(loginRequest.getUsername()).ifPresent(userEntity -> {
                int failedAttempts = userEntity.getFailedAttempts() + 1;
                if (userEntity.getFailedAttempts() >= 3 ) {
                    userEntity.setAccountNonLocked(false);
                    userEntity.setFailedAttempts(0);
                } else {
                    userEntity.setFailedAttempts(failedAttempts);
                }
                userRepository.save(userEntity);
            });
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (LockedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }
}
