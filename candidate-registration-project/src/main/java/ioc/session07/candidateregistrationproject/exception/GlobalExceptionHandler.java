package ioc.session07.candidateregistrationproject.exception;

import ioc.session07.candidateregistrationproject.common.response.ApiResponse;
import ioc.session07.candidateregistrationproject.common.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        ErrorResponse<Map<String, String>> errorResponse = new ErrorResponse<>(
                errors,
                request.getRequestURI(),
                LocalDateTime.now()
        );

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                "Dữ liệu đầu vào không hợp lệ",
                null,
                errorResponse,
                HttpStatus.BAD_REQUEST
        );

        return ResponseEntity.badRequest().body(response);
    }
}