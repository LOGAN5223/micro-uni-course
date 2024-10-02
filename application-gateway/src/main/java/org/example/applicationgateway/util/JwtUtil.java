package org.example.applicationgateway.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

@Component
public class JwtUtil {
    public static final String SECRET = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAmg7DJfu4hQtCPkrn9MUEzJYPvMnIOXLNPS08EnNPdi05LHryEiM4oqRvWkHbRboKcIN4ZBqzUlY0q2/5OHZ0MasUUxwE0LQsdXHd/VWktIdEC3dGD/y+55Derg2xHAEM51rmXfMImddfVaDZARWLHyTTkht38H6FcMJ3qTAHQUbMnT7GjjkTImwqLczitP6vZ6y5dk4g8B8APlLDVYiITuG6okdQx0pfWt/+wXJM3QnWPbNV0LF3GtY9MlNYyt7GEiyIR9mWmZV06ehd9HkGHMuR7403weRQz0obc4PWAlT1c7i9UuU9RIpwttJP9n6AoHdOJbPhkf1dO/Adi5+J4wIDAQAB";

    public void validateToken(final String token) throws NoSuchAlgorithmException, InvalidKeySpecException {
        Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token);
    }

    private Key getSignKey() throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//        return Keys.hmacShaKeyFor(keyBytes);
        return keyFactory.generatePublic(keySpec);
    }
}
