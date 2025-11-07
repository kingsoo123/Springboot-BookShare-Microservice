package com.book_network.security;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;


@Service
public class JwtService {

        // @Value("${spring.application.security.expiration}")
        // private long jwtExpiration;
        // @Value("${spring.application.security.secret-key}")
        // private  String SECRET_KEY;
        private static final String SECRET_KEY = "18db9bb35d16e94a71468c5c8432509c37ed1ad65720545ee5024c033eb312b7";
         private static final Integer jwtExpiration = 8640000;


    
    public String generateToken(UserDetails userDetails){
        return generateToken(new HashMap<>(), userDetails);
    }

    public String generateToken(Map <String, Object> claims, UserDetails userDetails) {
       return buildToken(claims,userDetails,jwtExpiration);
    }

        public String extractUsername(String token) {
        return extratClaim(token, Claims::getSubject);
    }

    public <T> T extratClaim(String token, Function<Claims, T> claimResolver) {
            final Claims claims= extractAllClaims(token);
            return claimResolver.apply(claims);
        }

    private Claims extractAllClaims(String token) {
        return Jwts
        .parserBuilder()
        .setSigningKey(getSignInKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
    }

    private String buildToken(Map<String,Object> extraClaims,
     UserDetails userDetails, 
     long jwtExpiration2) {
       var authorities = userDetails.getAuthorities()
       .stream().map(GrantedAuthority::getAuthority)
       .toList();

       return Jwts
       .builder()
       .setClaims(extraClaims)
       .setSubject(userDetails.getUsername())
       .setIssuedAt(new Date(System.currentTimeMillis()))
       .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
       .claim("authorities", authorities)
       .signWith(getSignInKey())
       .compact();
    }


    public boolean isTokenValid(String token,UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }



    private boolean isTokenExpired(String token) {
       return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
       return extratClaim(token, Claims::getExpiration);
    }

    private Key getSignInKey() {
       byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY); 
       return Keys.hmacShaKeyFor(keyBytes);
    }
}
