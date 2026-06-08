package com.example.miniproject.service;

import com.example.miniproject.model.dto.request.LoginRequest;
import com.example.miniproject.model.dto.request.LogoutRequest;
import com.example.miniproject.model.dto.request.PatientRegisterRequest;
import com.example.miniproject.model.dto.response.JWTResponse;
import com.example.miniproject.model.entity.*;
import com.example.miniproject.repository.PatientRepository;
import com.example.miniproject.repository.RevokeTokenRepository;
import com.example.miniproject.repository.UserRepository;
import com.example.miniproject.security.jwt.JWTProvider;
import com.example.miniproject.security.principal.UserPrincipal;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jWTProvider;
    private final RefreshTokenService refreshTokenService;
    private final RevokeTokenRepository revokeTokenRepository;

    @Transactional
    public Patient register(PatientRegisterRequest patientRegisterRequest) {
        User user = userRepository.save(
                User.builder()
                        .fullName(patientRegisterRequest.getFullName())
                        .email(patientRegisterRequest.getEmail())
                        .password(passwordEncoder.encode(patientRegisterRequest.getPassword()))
                        .roles(Set.of(Role.builder().id(1L).build()))
                        .enabled(true)
                        .build()
        );

        return patientRepository.save(
                Patient.builder()
                        .user(user)
                        .phone(patientRegisterRequest.getPhone())
                        .address(patientRegisterRequest.getAddress())
                        .city(patientRegisterRequest.getCity())
                        .build()
        );
    }

    public JWTResponse login(LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );
        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String accessToken = jWTProvider.generateToken(loginRequest.getEmail());
        RefreshToken refreshToken = refreshTokenService.generateRefreshToken(userPrincipal.getUser());
        return new JWTResponse(
                accessToken, refreshToken.getToken()
        );
    }

    @Transactional
    public void logout(LogoutRequest logoutRequest) {
        // Đưa access token vào blacklist
        RevokeToken revokeToken = RevokeToken.builder()
                .token(logoutRequest.getAccessToken())
                .revokedAt(LocalDateTime.now())
                .build();
        revokeTokenRepository.save(revokeToken);
        // Chuyển refresh token thành revoke
        refreshTokenService.revokeToken(logoutRequest.getRefreshToken());
    }
}
