package in.ashokit.exception;

public class FoodMenuAlreadyAvailable extends RuntimeException{
    public FoodMenuAlreadyAvailable(String message) {
        super(message);
    }
}
