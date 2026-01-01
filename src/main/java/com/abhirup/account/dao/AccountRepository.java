package com.abhirup.account.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.abhirup.account.model.Account;
import com.abhirup.account.model.Customer;

import jakarta.transaction.Transactional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {   
    Optional<Account> findByCustomer(Customer customer);

    // since internally executeUpdate() is executed which returns int
    @Transactional
    @Modifying
    int deleteByCustomer(Customer customer);
}
