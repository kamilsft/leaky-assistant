package main.java.dev.leaky.assistant.config;
import java.beans.BeanProperty;
import java.beans.Customizer;
import java.util.HexFormat;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    @Bean 
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean 
    public SecretKey secretKey(@Value("${JWT_SECRET}") String secret){
        byte[] keyBytes = HexFormat.of().parseHex(secret);

        if(keyBytes.length < 32){
            throw new IllegalArgumentException("JWT secret must be at least 32 bytes");
        }

        return new SecretKeySpec(keyBytes, "HmacSHA256");

    }

    @Bean 
    public JWTEncoder jwtEncoder(SecretKey key){
        return NimbusJwtEncoder.withSecretKey(key).build();
    }

    @Bean 
    public JWTDecoder jwtDecoder(SecretKey key){
        return NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session
                .sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login").permitAll()
                .anyRequest().authenticated())
            .oauth2ResourceServer(oauth2 ->
                oauth2.jwt(Customizer.withDefaults()));

        return http.build();    
    }
}
