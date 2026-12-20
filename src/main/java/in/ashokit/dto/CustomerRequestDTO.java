
package in.ashokit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CustomerRequestDTO(

        @NotBlank(message = "Customer name is required")
        String customerName,

        @Email(message = "Invalid email")
        @NotBlank(message = "Email is required")
        String customerEmail,

        @Pattern(
                regexp = "^[0-9]{10}$",
                message = "Phone number must contain exactly 10 digits"
        )
        String customerPhone,

        @NotBlank(message = "Delivery address is required")
        String deliveryAddress,

        String officeName,

        String floorOrDepartment,

        String deliveryInstructions,

        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$",
                message = "Password must contain at least 8 characters, one uppercase, one lowercase, one digit and one special character"
        )
        String password

) {
}
