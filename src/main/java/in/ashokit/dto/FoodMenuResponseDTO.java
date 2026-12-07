package in.ashokit.dto;

public record FoodMenuResponseDTO(  Long foodId,
         String foodName,
         String foodDescription,
                                    Boolean available) {
}
