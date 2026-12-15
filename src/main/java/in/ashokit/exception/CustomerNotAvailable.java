package in.ashokit.exception;

public class CustomerNotAvailable extends RuntimeException{
    public CustomerNotAvailable(String message) {
        super(message);
    }
}
