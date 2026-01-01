package com.abhirup.account.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.account.dto.AccountDto;
import com.abhirup.account.dto.CustomerAccountDto;
import com.abhirup.account.dto.CustomerDto;

@Mapper(componentModel = "spring")
public interface CustomerAccountMapper {
    @Mapping(target="account", source = "accountDto")
    CustomerAccountDto merge(AccountDto accountDto, CustomerDto customerDto);
}
