
package in.ashokit.dto;

public record CustomerResponseDTO(
        Long customerId,
        String customerName,
        String customerEmail,
        String customerPhone,
        String deliveryAddress,
        String officeName,
        String floorOrDepartment,
        String deliveryInstructions
) {
}
