package com.abhirup.account.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhirup.account.dto.CustomerAccountDto;
import com.abhirup.account.dto.CustomerDto;
import com.abhirup.account.dto.ResponseDto;
import com.abhirup.account.service.IAccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;

@Tag(
    name = "crud REST api for account",
    description = "crud REST api for account"
) // for spring doc
@RestController
@RequestMapping("account")
@RequiredArgsConstructor
public class AccountController {
    private final IAccountService accountSrv;

    @Operation(
        summary = "create account",
        description = "REST endopoint to create a account"
    ) // for spring doc - tells what this endpoint do
    @ApiResponse(
        responseCode = "201",
        description = "created"
    ) // for spring doc - tells what this endpoint returns on success
    @PostMapping
    public ResponseEntity<ResponseDto> create(@RequestBody @Valid CustomerDto customerDto) {
        accountSrv.createAccount(customerDto);

        return new ResponseEntity<>(
            ResponseDto.builder()
                .statusCode(Integer.toString(HttpStatus.CREATED.value()))
                .statusMsg("account created successfully")
                .build(),
            HttpStatus.CREATED
        );
    }

    @GetMapping("/fetch")
    public ResponseEntity<CustomerAccountDto> get(
        @RequestParam 
        @Pattern(regexp = "$|[0-9]{10}", message = "mobileNo must be 10 digits")
        String mobileNo
    ) {
        CustomerAccountDto ca = accountSrv.fetchAccount(mobileNo);
        return new ResponseEntity<>(ca, HttpStatus.OK);
    } 

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> delete(
        @RequestParam 
        @Pattern(regexp = "$|[0-9]{10}", message = "mobileNo must be 10 digits")
        String mobileNo
    ) {
        if (accountSrv.deleteAccount(mobileNo))
            return new ResponseEntity<>(
                ResponseDto.builder()
                    .statusCode(Integer.toString(HttpStatus.OK.value()))
                    .statusMsg("account deleted successfully")
                    .build(),
                HttpStatus.OK
            );
        else
            return new ResponseEntity<>(
            ResponseDto.builder()
                    .statusCode(Integer.toString(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .statusMsg("account created successfully")
                    .build(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
    }
}
