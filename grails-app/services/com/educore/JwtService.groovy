package com.educore

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service

import javax.crypto.SecretKey
import java.time.Instant
import java.util.Date

@Service
class JwtService {

    // NOTE: In production, store this secret securely (env var or vault). Keep length >= 32 bytes.
    String secret = System.getenv('JWT_SECRET') ?: 'CHANGE_ME_PLEASE_USE_ENV_VAR_32_CHARS_MINIM' // default; override in prod
    int expirationSeconds = (System.getenv('JWT_EXPIRES') ?: '3600') as Integer

    private SecretKey getSigningKey() {
        // use HMAC-SHA256
        return Keys.hmacShaKeyFor(secret.bytes)
    }

    String generateToken(Map claims) {
        Instant now = Instant.now()
        Date issuedAt = Date.from(now)
        Date exp = Date.from(now.plusSeconds(expirationSeconds))

        Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(issuedAt)
                .setExpiration(exp)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact()
    }

    Map parseToken(String token) {
        def parsed = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
        return parsed.getBody()
    }
}
