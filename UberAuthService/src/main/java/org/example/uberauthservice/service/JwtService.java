package org.example.uberauthservice.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService implements CommandLineRunner {
    @Value("${jwt.expiry}")
    private int expiry;

    @Value("${jwt.secret}")
    private String SECRET;


    public String createJwtToken(Map<String, Object> payload, String email){
        Date now=new Date();
        Date expiryDate=new Date(now.getTime()+expiry*1000L);
        return Jwts.builder()
                .claims(payload)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(expiryDate)
                .subject(email)
                .signWith(getSigningKey())
                .compact();
    }

    public String createToken(String email){
        return createJwtToken(new HashMap<>(), email);
    }
    private Key getSigningKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    // Extracts the entire payload (all claims)
    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSigningKey()) // Verifies signature
                .build()
                .parseSignedClaims(token)    // Parses the JWS
                .getPayload();               // Replaces deprecated getBody()
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Date getExpirationDate(String token){
        return extractClaim(token,Claims::getExpiration);
    }

    private boolean tokenIsExpired(String token){
        //checks if the token expiry was before current timestamp or not
        return getExpirationDate(token).before(new Date());
    }

    private String extractEmail(String token){
        return extractClaim(token,Claims::getSubject);
    }
    public boolean validateToken(String token, String email){
        String emailFetchedfromToken = extractEmail(token);
        if(emailFetchedfromToken.equals(email) && !tokenIsExpired(token)){
            return true;
        }
        return false;
    }

    //to extract any king of payload
    public Object extractPayload(String token, String payload){
        Claims claims=extractAllClaims(token);
        return (Object) claims.get(payload);
    }
    @Override
    public void run(String... args) throws Exception {
        Map<String, Object> mp= new HashMap<>();
        mp.put("name" , "khalikansari");
        mp.put("phoneNumber" ,"4738439438490");
        String token=createJwtToken(mp,"khalik@email.com");
        System.out.println("token generated is : " +token);
        System.out.println(extractPayload(token,"phoneNumber"));
    }
}
