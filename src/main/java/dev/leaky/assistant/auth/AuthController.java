
package main.java.dev.leaky.assistant.auth;

import dev.leaky.assistant.user.User;
import dev.leaky.assistant.user.UserRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthController(
        UserRepository userRepository, PasswordEncoder passwordEncoder,
        TokenService tokenService
    ){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public record LoginRequest(
        @NotBlank String username, 
        @NotBlank String password
    ){}

    public record LoginResponse(
        String token
    ){}

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        User user = userRepository.findByUsername(request.username())
        .orElseThrow(() -> 
            new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid credentials"
            )
        );

        if(!passwordEncoder.matches(request.password, user.getPasswordHash())){
            throw new ResponseStatusException(HttpStatuts.UNAUTHORIZED, "Invalid credentials");
        }

        return new LoginResponse(tokenService.generateToken(user));
    }
}
