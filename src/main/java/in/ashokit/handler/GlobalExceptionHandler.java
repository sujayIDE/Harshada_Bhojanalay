package in.ashokit.handler;

import in.ashokit.dto.ErrorResponse;
import in.ashokit.exception.FoodCategoryAlreadyAvailable;
import in.ashokit.exception.FoodCategoryNotAvailable;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FoodCategoryAlreadyAvailable.class)
    public ResponseEntity<ErrorResponse> handleFoodCategoryAlreadyAvailable(FoodCategoryAlreadyAvailable ex, HttpServletRequest httpRequest)
    {
        HttpStatus httpStatus=HttpStatus.CONFLICT;
        ErrorResponse errorResponse=new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                httpStatus.value(),
                httpRequest.getRequestURI()
        );
        return new ResponseEntity<>(errorResponse,httpStatus);
    }

    @ExceptionHandler(FoodCategoryNotAvailable.class)
    public ResponseEntity<ErrorResponse> handleFoodCategoryNotAvailable(FoodCategoryNotAvailable ex, HttpServletRequest httpRequest)
    {
        HttpStatus httpStatus=HttpStatus.NOT_FOUND;
        ErrorResponse errorResponse=new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                httpStatus.value(),
                httpRequest.getRequestURI()
        );
        return new ResponseEntity<>(errorResponse,httpStatus);
    }
}
