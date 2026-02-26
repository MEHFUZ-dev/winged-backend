package com.example.portfolio.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // 🔥 MUST be at least 256-bit Base64 encoded
    private static final String SECRET_KEY =
            "ZmY0ZjQ3Y2M0N2Y4NTJhMzM0NzE2YzJhZjc4N2E5N2M0ZTFlNzY0Y2YxMjM0NTY3ODkw";

    private SecretKey generateKey() {
        byte[] decode = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(decode);
    }

    // ================= GENERATE TOKEN =================
    public String generateToken(String username) {

        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuer("PortfolioApp")
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60) // 1 hour
                )
                .signWith(generateKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ================= EXTRACT USERNAME =================
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // ================= EXTRACT EXPIRATION =================
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // ================= EXTRACT GENERIC CLAIM =================
    public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    // ================= EXTRACT ALL CLAIMS =================
    private Claims extractAllClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(generateKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            throw new RuntimeException("Invalid JWT token");
        }
    }

    // ================= TOKEN VALIDATION =================
    public boolean isTokenValid(String jwt, UserDetails userDetails) {

        final String userName = extractUserName(jwt);

        return userName.equals(userDetails.getUsername())
                && !isTokenExpired(jwt);
    }

    // ================= CHECK EXPIRY =================
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
}
