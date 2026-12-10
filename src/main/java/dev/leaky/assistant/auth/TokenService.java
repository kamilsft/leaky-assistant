package main.java.dev.leaky.assistant.auth;

import java.time.Instant;
import java.util.List;

import main.java.dev.leaky.assistant.user.User;

@Service
public class TokenService {
   
    private final jwtEncoder jwtEncoder;

    public TokenService(JwtEncoder jwtEncoder){
        this.jwtEncoder = jwtEncoder;
    }

    public String generateToken(User user) {

    Instant now = Instant.now();

    JwtClaimsSet claims = JwtClaimsSet.builder()
            .subject(user.getId().toString())
            .claim("username", user.getUsername())
            .claim("roles", List.of(user.getRole().toString()))
            .issuedAt(now)
            .expiresAt(now.plusSeconds(3600))
            .build();

    JwsHeader header = JwsHeader
            .with(MacAlgorithm.HS256)
            .build();

    return jwtEncoder.encode(
            JwtEncoderParameters.from(header, claims)
    ).getTokenValue();
}
}
