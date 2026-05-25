package org.example.vtibackenddtn2509usermanagement.exception;


import lombok.extern.slf4j.Slf4j;
import org.example.vtibackenddtn2509usermanagement.common.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<BaseResponse<Object>> handleApplicationException(ApplicationException e)
    {
        return ResponseEntity.status(e.getHttpStatus()).body(new BaseResponse<>(e.getCode(), null, e.getMessage()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<BaseResponse<Object>> handleRuntimeException(RuntimeException e)
    {
        log.error("Exception", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new BaseResponse<>(400, null, "System error, please try later!"));
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<BaseResponse<Object>> handleAuthorizationDeniedException(AuthorizationDeniedException e)
    {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new BaseResponse<>(403, e.getMessage(), "Access denied!"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        List<String> errorMessages = new ArrayList<>();

        for (FieldError fieldError : fieldErrors) {
            String errorMessage = fieldError.getField() + ": " + fieldError.getDefaultMessage();
            errorMessages.add(errorMessage);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BaseResponse<>(400, errorMessages, "Invalid data, please try again!"));
    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<BaseResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
//
//        String message = ex.getBindingResult()
//                .getFieldErrors()
//                .stream()
//                .map(err -> err.getField() + ": " + err.getDefaultMessage())
//                .findFirst()
//                .orElse("Validation failed");
//
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body(new BaseResponse<>(null, message));
//    }
}
