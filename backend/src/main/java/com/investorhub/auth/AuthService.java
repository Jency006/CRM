package com.investorhub.auth;

import com.investorhub.user.Role;
import com.investorhub.user.RoleRepository;
import com.investorhub.user.User;
import com.investorhub.user.UserRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.util.Base64;
import java.util.HexFormat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final SecureRandom secureRandom = new SecureRandom();
    private final long refreshTokenDays;
    private final long accessTokenMinutes;

    public AuthService(
        UserRepository userRepository,
        RoleRepository roleRepository,
        RefreshTokenRepository refreshTokenRepository,
        PasswordEncoder passwordEncoder,
        JwtService jwtService,
        @Value("${app.jwt.refresh-token-days:7}") long refreshTokenDays,
        @Value("${app.jwt.access-token-minutes:15}") long accessTokenMinutes
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenDays = refreshTokenDays;
        this.accessTokenMinutes = accessTokenMinutes;
    }

    @Transactional
    public AuthDtos.TokenResponse register(AuthDtos.RegisterRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new IllegalArgumentException("An account already exists for this email");
        }
        Role investorRole = roleRepository.findByName("INVESTOR")
            .orElseThrow(() -> new IllegalStateException("INVESTOR role is missing"));
        User user = new User(
            normalizedEmail,
            passwordEncoder.encode(request.password()),
            request.firstName().trim(),
            request.lastName().trim()
        );
        user.addRole(investorRole);
        userRepository.save(user);
        return issueTokens(user);
    }

    @Transactional
    public AuthDtos.TokenResponse login(AuthDtos.LoginRequest request) {
        User user = userRepository.findWithRolesByEmailIgnoreCase(request.email().trim())
            .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
        if (!user.isEnabled() || user.isAccountLocked()
            || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        return issueTokens(user);
    }

    @Transactional
    public AuthDtos.TokenResponse refresh(AuthDtos.RefreshRequest request) {
        String tokenHash = hash(request.refreshToken());
        RefreshToken stored = refreshTokenRepository.findUsableByHashWithUser(tokenHash)
            .filter(RefreshToken::isUsable)
            .orElseThrow(() -> new BadCredentialsException("Refresh token is invalid or expired"));
        stored.revoke();
        return issueTokens(stored.getUser());
    }

    @Transactional
    public void logout(AuthDtos.RefreshRequest request) {
        refreshTokenRepository.findUsableByHashWithUser(hash(request.refreshToken()))
            .ifPresent(RefreshToken::revoke);
    }

    private AuthDtos.TokenResponse issueTokens(User user) {
        byte[] bytes = new byte[48];
        secureRandom.nextBytes(bytes);
        String refreshToken = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        OffsetDateTime expiresAt = OffsetDateTime.now().plusDays(refreshTokenDays);
        RefreshToken stored = new RefreshToken(user, hash(refreshToken), expiresAt);
        refreshTokenRepository.save(stored);
        String accessToken = jwtService.generateAccessToken(user);
        return new AuthDtos.TokenResponse(
            accessToken,
            refreshToken,
            "Bearer",
            accessTokenMinutes * 60
        );
    }

    private String hash(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is unavailable", exception);
        }
    }
}

