package in.ashokit.exception;

public class CustomerAlreadyExist extends RuntimeException{
    public CustomerAlreadyExist(String message) {
        super(message);
    }
}
