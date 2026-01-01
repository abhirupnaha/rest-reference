package com.abhirup.account.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public interface ICustomException {
    HttpStatus getStatus();
    LocalDateTime getTime();
}
