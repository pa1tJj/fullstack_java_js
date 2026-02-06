package com.jone.backfront.authentication.jwt;

import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {
	@Value("${jwt.secret}")
	private String secretKey;
	
	@Value("${jwt.expiration}")
	private Long jwtExpiration;
	
	private Key getSigningKey() {
		byte[] bytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(bytes);
	}
	
	public String generateToken(String username, List<String> roles) {
		Date date = new Date();
		String token = Jwts.builder()
				           .setSubject(username)
				           .claim("role", roles)
				           .setIssuedAt(date)
				           .setExpiration(new Date(date.getTime() + jwtExpiration * 1000))
				           .signWith(getSigningKey(), SignatureAlgorithm.HS256)
				           .compact();
		return token;
	}
	
	public String getUsernameFromToken(String token) {
		return Jwts.parserBuilder()
				   .setSigningKey(getSigningKey())
				   .build()
				   .parseClaimsJws(token)
				   .getBody()
				   .getSubject();
	}
	
	public Boolean validate(String token) {
		try {
			Jwts.parserBuilder()
		        .setSigningKey(getSigningKey())
		        .build()
		        .parseClaimsJws(token);
		    return true;
		} catch (Exception e) {
			System.out.print("error detail:" + e.getMessage());
		}
		return false;
	}
}
