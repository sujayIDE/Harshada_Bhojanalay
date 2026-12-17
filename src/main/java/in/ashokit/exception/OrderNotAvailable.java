package in.ashokit.exception;

public class OrderNotAvailable extends RuntimeException{
    public OrderNotAvailable(String message) {
        super(message);
    }
}
