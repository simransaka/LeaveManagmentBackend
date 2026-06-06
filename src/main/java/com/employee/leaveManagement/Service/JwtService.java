package com.employee.leaveManagement.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Set;

import javax.crypto.SecretKey;

import org.springframework.boot.security.autoconfigure.SecurityProperties.User;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.TemporaryEmployeeData;
import com.employee.leaveManagement.Entity.Users;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    //secret key - 32 bytes or 256 bits - HMAC-SHA256
    private String jwtSecretKey = "ddgdbydjsmsjjsmhdgdndjsksjbdddjdkddk";

    //generate secret key instance which will be used with HMAC-SHA algorithm 
    //for more notes check your diary
    public SecretKey generateSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    } 

    public String createToken(Users user){
        return Jwts.builder()
                .subject(user.getUserId().toString())
                .claim("emailId", user.getEmailId())
                .claim("role", "ROLE_" + user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(generateSecretKey())
                .compact();
    }

    public Long generateUserIdFromToken(String token){
        Claims claims = Jwts.parser()   //parsing the token
                            .verifyWith(generateSecretKey()) 
                            .build()
                            .parseSignedClaims(token) 
                            .getPayload();
        return Long.valueOf(claims.getSubject());
    }

    public String generateRoleFromToken(String token){
        Claims claims = Jwts.parser()
                            .verifyWith(generateSecretKey())
                            .build()
                            .parseSignedClaims(token)
                            .getPayload();
        return String.valueOf(claims.get("role", String.class));
    }

}
