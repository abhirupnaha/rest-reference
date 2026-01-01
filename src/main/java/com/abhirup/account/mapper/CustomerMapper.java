package com.abhirup.account.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.account.dto.CustomerDto;
import com.abhirup.account.model.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto mapToCustomerDto(Customer customer);

    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Customer mapToCustomer(CustomerDto customer);
}
