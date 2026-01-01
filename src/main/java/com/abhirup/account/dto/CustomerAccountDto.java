package com.abhirup.account.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class CustomerAccountDto {
    private String name;

    private String email;

    private String mobileNo;

    private AccountDto account;
}
