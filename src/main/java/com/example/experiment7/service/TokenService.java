package com.example.experiment7.service;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
	private final JwtEncoder jwtEncoder;
	private final String issuer;
	private final long expirationSeconds;

	public TokenService(
			JwtEncoder jwtEncoder,
			@Value("${app.jwt.issuer}") String issuer,
			@Value("${app.jwt.expiration-seconds}") long expirationSeconds
	) {
		this.jwtEncoder = jwtEncoder;
		this.issuer = issuer;
		this.expirationSeconds = expirationSeconds;
	}

	public String generateToken(Authentication authentication) {
		Instant now = Instant.now();
		Instant expiresAt = now.plusSeconds(expirationSeconds);

		List<String> roles = authentication.getAuthorities().stream()
				.map(GrantedAuthority::getAuthority)
				.toList();

		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(issuer)
				.subject(authentication.getName())
				.issuedAt(now)
				.expiresAt(expiresAt)
				.claim("roles", roles)
				.build();

		JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

		return jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();
	}

	public long getExpirationSeconds() {
		return expirationSeconds;
	}
}
