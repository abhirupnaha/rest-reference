package com.abhirup.account.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException 
    extends RuntimeException
    implements ICustomException {

    private LocalDateTime time;
    private HttpStatus status;

    public ResourceNotFoundException(String resourceName, String fieldName, String fieldValue) {
        super(
            String.format("%s not found with given input data %s: %s",
            resourceName,
            fieldName,
            fieldValue
        ));
        time = LocalDateTime.now();
        status = HttpStatus.NOT_FOUND;
    }

    @Override
    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public LocalDateTime getTime() {
        return time;
    }
}
