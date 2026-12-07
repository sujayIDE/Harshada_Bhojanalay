package in.ashokit.exception;

public class FoodMenuNotAvailable extends RuntimeException{
    public FoodMenuNotAvailable(String message) {
        super(message);
    }
}
