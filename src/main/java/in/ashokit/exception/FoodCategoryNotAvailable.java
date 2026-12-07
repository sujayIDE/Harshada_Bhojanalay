package in.ashokit.exception;

public class FoodCategoryNotAvailable extends RuntimeException{
    public FoodCategoryNotAvailable(String message) {
        super(message);
    }
}
