package com.abhirup.account.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.abhirup.account.dto.AccountDto;
import com.abhirup.account.model.Account;
import com.abhirup.account.model.Customer;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(source = "customer", target="customerId", qualifiedByName = "customerIdMapper")
    AccountDto mapToAccountDto(Account account);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "customer", ignore = true)
    Account mapToAccount(AccountDto accountDto);

    @Named("customerIdMapper")
    public default Long customerIdMapper(Customer customer) {
        if (customer == null) return null;
        return customer.getCustomerId();
    }
}