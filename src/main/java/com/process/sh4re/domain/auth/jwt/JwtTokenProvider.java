package com.process.sh4re.domain.auth.jwt;

import com.process.sh4re.domain.auth.application.usecase.RefreshUseCase;
import com.process.sh4re.domain.auth.domain.enums.TokenStatus;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.global.exception.ApplicationException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Slf4j
@Component
public class JwtTokenProvider {

    private final RefreshUseCase refreshTokenService;
    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    public JwtTokenProvider(RefreshUseCase refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    private Key getSigningKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateAccessToken(User user, String tenantId) {
        return generateToken(user, accessTokenExpiration, false, tenantId);
    }

    public String generateRefreshToken(User user, String tenantId) {
        return generateToken(user, refreshTokenExpiration, true, tenantId);
    }

    private String generateToken(User user, long expiration, boolean isRefreshToken, String tenantId) {
        long now = System.currentTimeMillis();
        Date issuedAt = new Date(now);
        Date expiryDate = new Date(now + expiration);

        return Jwts.builder()
                .setHeader(createHeader())
                .setClaims(isRefreshToken ? new HashMap<>() : createClaims(user))
                .setSubject(user.getUserUsername())
                .setIssuedAt(issuedAt)
                .setExpiration(expiryDate)
                .setAudience(tenantId)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Map<String, Object> createHeader() {
        Map<String, Object> header = new HashMap<>();
        header.put("typ", "JWT");
        header.put("alg", "HS256");
        return header;
    }

    private Map<String, Object> createClaims(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getUserId());
        claims.put("role", user.getUserRole());
        return claims;
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Long extractUserId(String token) {
        return extractAllClaims(token).get("id", Long.class);
    }

    public String extractTenantId(String token) {
        String tenantId = extractAllClaims(token).getAudience();
        if (!StringUtils.hasText(tenantId)) {
//            throw new ApplicationException(AuthStatusCode.INVALID_JWT.getHttpStatus());
        }
        return tenantId;
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
//            throw new ApplicationException(AuthStatusCode.EXPIRED_JWT.getHttpStatus(), e);
        } catch (UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e) {
//            throw new ApplicationException(AuthStatusCode.INVALID_JWT.getHttpStatus(), e);
        }
        return null;
    }

    public Role extractRoleFromJwt(String jwt) {
        Claims claims = extractAllClaims(jwt);
        String roleStr = claims.get("role", String.class);
        return Role.valueOf(roleStr);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        try {
            return extractExpiration(token).before(new Date());
        } catch (ExpiredJwtException e) {
            return true;
        }
    }

    public TokenStatus validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            Claims claims = extractAllClaims(token);
            if (!StringUtils.hasText(claims.getAudience())) {
                return TokenStatus.INVALID;
            }
            return TokenStatus.AUTHENTICATED;
        } catch (ExpiredJwtException e) {
            return TokenStatus.EXPIRED;
        } catch (UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e) {
            return TokenStatus.INVALID;
        }
    }
}
