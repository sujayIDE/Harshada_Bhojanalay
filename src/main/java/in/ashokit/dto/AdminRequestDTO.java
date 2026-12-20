
package in.ashokit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdminRequestDTO(

        @NotBlank(message = "Admin name is required")
        String adminName,

        @NotBlank(message = "Admin email is required")
        @Email(message = "Enter a valid email address")
        String adminEmail,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password

) {
}
