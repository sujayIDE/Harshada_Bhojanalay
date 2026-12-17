package in.ashokit.exception;

public class OrderItemNotAvailable extends RuntimeException{
    public OrderItemNotAvailable(String message) {
        super(message);
    }
}
