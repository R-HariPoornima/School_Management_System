package com.example.school_management_system.security;

import java.util.Date;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import org.springframework.stereotype.Component;
import org.springframework.security.core.userdetails.UserDetails;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil { //generate tokens after authentication,validate them
private final Key SECRET_KEY=Keys.hmacShaKeyFor( //this creates a secure key using the string converted into bytes
        "your-super-secret-key-should-be-long-enough-256bits".getBytes(StandardCharsets.UTF_8)//charsets ensures proper byte coding
);

private final long ACCESS_TOKEN_EXPIRATION = 1000*60*60*24;// 1 day
private final long REFRESH_TOKEN_EXPIRATION = 1000*60*60*24*7;//7 days

    public String generateAccessToken(String username) {
        return generateToken(username,ACCESS_TOKEN_EXPIRATION);//generates the username to know the identity of the user JWT is stateless did not remember the user's data by storing username in the token the server can easily identify the user instead of querying into the DB
    }

    public String generateRefreshToken(String username) {
        return generateToken(username,REFRESH_TOKEN_EXPIRATION);
    }

    private String  generateToken(String subject, long expiration) {
           return Jwts.builder() // creates a jwt builder object
                   .setSubject(subject)//sets a username ie subject
                   .setIssuedAt(new Date())//sets the curent time of the token issued
                   .setExpiration(new Date(System.currentTimeMillis() + expiration))//sets the expiration date calculates the future time in milli seconds
                   .signWith(SECRET_KEY,SignatureAlgorithm.HS256)//signs the token with secret key with HS256 algo
                   .compact();//converts JWT object into a string ie token
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody().getSubject();
    }

    public boolean validateToken(String token,UserDetails userDetails) {
        try{
            final String username=extractUsername(token);
            return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
        }catch(Exception e){
            return false;
        }
    }
private boolean isTokenExpired(String token) {
        return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody().getExpiration().before(new Date());//gets the expiration date from the token and checks if its before the current date and time
}

}
