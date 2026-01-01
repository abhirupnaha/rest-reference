package com.abhirup.account.service;

import com.abhirup.account.dto.CustomerAccountDto;
import com.abhirup.account.dto.CustomerDto;

public interface IAccountService {
    void createAccount(CustomerDto customerDto);

    CustomerAccountDto fetchAccount(String mobileNo);

    boolean deleteAccount(String mobileNo);
}
