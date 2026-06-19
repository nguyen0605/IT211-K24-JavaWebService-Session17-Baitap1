package com.example.bt1.service;

import com.example.bt1.model.VerifiedTicketPayload;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

@Service
public class MovieTicketJwtService {

    private static final String SUBJECT = "user@movieticket.com";
    private final SecretKey signingKey =
            Keys.hmacShaKeyFor("movie-ticket-secret-key-must-be-32b".getBytes(StandardCharsets.UTF_8));

    public String explainFailureReason() {
        return """
                JWT bị coi là không hợp lệ vì token được ký bằng một secret key nhưng lại bị xác minh bằng key khác.
                Với HMAC HS256, key dùng để ký và key dùng để kiểm tra chữ ký phải là cùng một key.
                Khi đoạn mã cũ tạo ra `differentKey`, chữ ký trong token không còn khớp nên parser ném lỗi xác thực.
                """;
    }

    public String generateToken() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", 123L);
        claims.put("roles", "USER");

        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600_000);

        return Jwts.builder()
                .claims(claims)
                .subject(SUBJECT)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(signingKey)
                .compact();
    }

    public VerifiedTicketPayload verifyAndExtract(String jwtToken) {
        Claims claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();

        Number userIdValue = claims.get("userId", Number.class);
        return new VerifiedTicketPayload(
                claims.getSubject(),
                userIdValue.longValue(),
                claims.get("roles", String.class)
        );
    }
}
