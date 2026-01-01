package com.abhirup.account.dto;

import com.abhirup.account.constant.AccountType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class AccountDto {
    @NotNull(message = "accountId cannot be null")
    private Long accountId;

    @NotNull(message = "accountType cannot be null")
    private AccountType accountType;

    @NotBlank(message = "branchAddress canot null or empty")
    private String branchAddress;

    private Long customerId;
}
