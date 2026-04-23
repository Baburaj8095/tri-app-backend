package com.demoapp.server.security;

import com.demoapp.server.config.AppProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private final AppProperties appProperties;

    public JwtService(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    public String generateToken(JwtUser user) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(appProperties.getJwt().getTtlMinutes(), ChronoUnit.MINUTES);
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.role());
        claims.put("destination", user.destination());
        claims.put("permissions", user.permissions());
        return Jwts.builder()
                .setSubject(user.userId())
                .setIssuer(appProperties.getJwt().getIssuer())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiresAt))
                .addClaims(claims)
                .signWith(Keys.hmacShaKeyFor(appProperties.getJwt().getSecret().getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(appProperties.getJwt().getSecret().getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}