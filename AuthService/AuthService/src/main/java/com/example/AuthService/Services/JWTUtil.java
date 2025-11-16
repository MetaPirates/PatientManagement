package com.example.AuthService.Services;

import com.example.AuthService.DTO.LoginReqDTO;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

@Service
public class JWTUtil {


    private byte[] secret ="12341234123412341234123412341234".getBytes() ;

    private SecretKey secretkey = Keys.hmacShaKeyFor(secret);

    public String generateToken(LoginReqDTO reqDTO){
        return Jwts.builder().claim("scope",reqDTO.getDesignation())
                .signWith(SignatureAlgorithm.HS256,secret)
                .expiration(new Date(new Date().getTime() + 24 * 60 * 60 * 1000))
                .compact();
    }
    public String validatetoken(String token){
        try {
          var claims=Jwts.parser().verifyWith(secretkey).build().parseSignedClaims(token);
          String scope=claims.getBody().get("scope").toString();

            return scope;
        } catch (JwtException e) {
            throw new RuntimeException(e);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }

    }
}
