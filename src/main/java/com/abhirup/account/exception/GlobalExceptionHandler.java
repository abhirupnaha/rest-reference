package com.abhirup.account.exception;

import java.time.LocalDateTime;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.abhirup.account.dto.ErrorResponseDto;

@ControllerAdvice
@Order(2)
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> exceptionHandler(
        Exception e,
        WebRequest webRequest
    ) {
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .errorMessage(e.getMessage())
                .errorTime(LocalDateTime.now())
                .build(),
            HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> customerAlreadyExistsExceptionHandler(
        CustomerAlreadyExistsException ce,
        WebRequest webRequest
    ) {
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(ce.getStatus())
                .errorMessage(ce.getMessage())
                .errorTime(ce.getTime())
                .build(),
            ce.getStatus()
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> resourceNotFoundExceptionHandler(
        ResourceNotFoundException re,
        WebRequest webRequest
    ) {
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(re.getStatus())
                .errorMessage(re.getMessage())
                .errorTime(re.getTime())
                .build(),
            re.getStatus()
        );
    }
}