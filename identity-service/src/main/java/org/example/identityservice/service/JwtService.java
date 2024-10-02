//package org.example.identityservice.service;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
//
//import java.security.Key;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//@Component
//public class JwtService {
//    public static final String SECRET = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAmg7DJfu4hQtCPkrn9MUEzJYPvMnIOXLNPS08EnNPdi05LHryEiM4oqRvWkHbRboKcIN4ZBqzUlY0q2/5OHZ0MasUUxwE0LQsdXHd/VWktIdEC3dGD/y+55Derg2xHAEM51rmXfMImddfVaDZARWLHyTTkht38H6FcMJ3qTAHQUbMnT7GjjkTImwqLczitP6vZ6y5dk4g8B8APlLDVYiITuG6okdQx0pfWt/+wXJM3QnWPbNV0LF3GtY9MlNYyt7GEiyIR9mWmZV06ehd9HkGHMuR7403weRQz0obc4PWAlT1c7i9UuU9RIpwttJP9n6AoHdOJbPhkf1dO/Adi5+J4wIDAQAB";
//
//    public void validateToken(final String token){
//        Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token);
//    }
//
//    public String generateToken(String username){
//        Map<String, Object> claims = new HashMap<>();
//        return createToken(claims, username);
//    }
//
//    private String createToken(final Map<String, Object> claims, final String username){
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(username)
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
//                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();
//    }
//
//    private Key getSignKey(){
//        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//}
