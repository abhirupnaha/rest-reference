package com.abhirup.account.service.impl;

import org.springframework.stereotype.Service;

import com.abhirup.account.constant.AccountConstant;
import com.abhirup.account.dao.AccountRepository;
import com.abhirup.account.dao.CustomerRepository;
import com.abhirup.account.dto.CustomerAccountDto;
import com.abhirup.account.dto.CustomerDto;
import com.abhirup.account.exception.CustomerAlreadyExistsException;
import com.abhirup.account.exception.ResourceNotFoundException;
import com.abhirup.account.mapper.AccountMapper;
import com.abhirup.account.mapper.CustomerAccountMapper;
import com.abhirup.account.mapper.CustomerMapper;
import com.abhirup.account.model.Account;
import com.abhirup.account.model.Customer;
import com.abhirup.account.service.IAccountService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {
    private final CustomerMapper customerMapper;
    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final AccountMapper accountMapper;
    private final CustomerAccountMapper customerAccountMapper;

    @Override
    @Transactional
    public void createAccount(CustomerDto customerDto) {
        Customer newCustomer = createCustomer(customerDto);
        Account newAccount = new Account();
        newAccount.setAccountType(AccountConstant.SAVING);
        newAccount.setBranchAddress(AccountConstant.ADDRESS);
        newAccount.setCustomer(newCustomer);

        accountRepo.save(newAccount);
    }

    private Customer createCustomer(CustomerDto customerDto) {
        if (customerRepo.findByMobileNo(customerDto.getMobileNo()).isPresent())
            throw new CustomerAlreadyExistsException(
                "customer with mobile no " + 
                customerDto.getMobileNo() + 
                " already exists"
            );  
        
        return customerRepo.save(customerMapper.mapToCustomer(customerDto));
    }

    @Override
    @Transactional
    public CustomerAccountDto fetchAccount(String mobileNo) {
        Customer c = customerRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Customer", "mobileNo", mobileNo)
        );
        Account a = accountRepo.findByCustomer(c).orElseThrow(
            () -> new ResourceNotFoundException(
                "Account", 
                "customer", 
                customerMapper.mapToCustomerDto(c).toString()
            )
        );
        return customerAccountMapper.merge(
            accountMapper.mapToAccountDto(a), 
            customerMapper.mapToCustomerDto(c)
        );
    }

    @Override
    @Transactional
    public boolean deleteAccount(String mobileNo) {
        Customer c = customerRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException(
                "Customer", 
                "mobileNo", 
                mobileNo
            )
        );
        accountRepo.deleteByCustomer(c);
        customerRepo.delete(c);
        return true;
    }
}
