package in.ashokit.dto;

public record LoginResponseDTO(
        String token,
        String tokenType,
        long expiresIn
) {
}