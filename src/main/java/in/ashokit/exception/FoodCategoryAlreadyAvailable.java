package in.ashokit.exception;

public class FoodCategoryAlreadyAvailable extends RuntimeException{
    public FoodCategoryAlreadyAvailable(String message) {
        super(message);
    }
}
