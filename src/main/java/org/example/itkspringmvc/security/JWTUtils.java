package org.example.itkspringmvc.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.example.itkspringmvc.enams.Role;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Component
public class JWTUtils {
    @Value("${secret.access}")
    private String secretAccessKey;
    @Value("${secret.refresh}")
    private String secretRefreshKey;
    @Value("${jwt.live.access:36000}")
    private long EXPIRATION_ACCESS_TIME;
    @Value("${jwt.live.refresh:604800000}")
    private long EXPIRATION_REFRESH_TIME;
    private Key keyAccess;
    private Key keyRefresh;

    @PostConstruct
    public void init() {
        keyAccess = Keys.hmacShaKeyFor(secretAccessKey.getBytes());
        keyRefresh = Keys.hmacShaKeyFor(secretRefreshKey.getBytes());
    }

    /*Метод для генерации JWT токена на основе данных пользователя*/
    public String generateToken(UserDetails userDetails) {
        Claims claims = Jwts.claims().setSubject(userDetails.getUsername());
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        claims.put("role", roles);
        return createToken(claims, userDetails.getUsername(), keyAccess, EXPIRATION_ACCESS_TIME);
    }

    // Метод для генерации токена обновления (refresh token) с дополнительными данными

    public String generateRefreshToken(HashMap<String, Object> claims, UserDetails userDetails){
        return createToken(claims, userDetails.getUsername(), keyRefresh, EXPIRATION_REFRESH_TIME);
    }

    private String createToken(Map<String,Object> claims, String subject, Key key, long expiration){
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    // Метод для извлечения имени пользователя из токена
    private <T> T extractClaims(String token, Function<Claims, T> claimsTFunction) {
        return claimsTFunction
                .apply(Jwts.parserBuilder()
                        .setSigningKey(keyAccess)
                        .build()
                        .parseClaimsJws(token)
                        .getBody());
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaims(token, Claims::getExpiration).before(new Date());
    }
}
