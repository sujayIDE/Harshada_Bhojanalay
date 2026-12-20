package in.ashokit.service;

import in.ashokit.dto.LoginRequestDTO;
import in.ashokit.dto.LoginResponseDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    public LoginResponseDTO login(LoginRequestDTO requestDTO) {

        // Authenticate admin credentials
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDTO.email(),
                        requestDTO.password()
                )
        );

        // Generate JWT token
        String token = jwtService.generateToken(
                authentication.getName(),
                "ADMIN"
        );

        // Return token response
        return new LoginResponseDTO(
                token,
                "Bearer",
                jwtExpiration
        );
    }
}