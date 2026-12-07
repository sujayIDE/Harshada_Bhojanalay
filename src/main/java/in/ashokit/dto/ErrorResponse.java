package in.ashokit.dto;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime localDateTime,
                            String message,
                            Integer status,
                            String path) {

}
