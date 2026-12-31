package org.hadaka.bankmanagementapi.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
public class JWTService {
    private final JwtEncoder jwtEncoder;
    private final long expirationMinutes;

    public JWTService(JwtEncoder jwtEncoder,
                      @Value("${app.jwt.expiration-minutes:30}") long expirationMinutes) {
        this.jwtEncoder = jwtEncoder;
        this.expirationMinutes = expirationMinutes;
    }

    public String generateToken(Authentication auth) {
        Instant now = Instant.now();
        List<String> roles = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority) // ex: "ROLE_ADMIN", "ROLE_CUSTOMER" and "ROLE_EMPLOYEE".
                .toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("bank-management-api")
                .issuedAt(now)
                .expiresAt(now.plus(expirationMinutes, ChronoUnit.MINUTES))
                .subject(auth.getName())
                .claim("roles", roles)
                .build();
        System.out.println(auth.getName());
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}
