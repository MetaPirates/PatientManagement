package com.example.api_gateway.Util;


import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Arrays;
import java.util.Base64;
@Component
public class JWTUtil {

    private byte[] secretkey="12341234123412341234123412341234".getBytes();


    public boolean hasRole(String token,String requiredRole){
        DecodedJWT jwt= JWT.decode(token);
        Claim claim= jwt.getClaim("scope");
        String role=claim.asString();
        if(role.equals(requiredRole)){
            return true;
        }
        else{
            return false;
        }
    }
}
