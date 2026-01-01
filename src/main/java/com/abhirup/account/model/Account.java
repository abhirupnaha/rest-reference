package com.abhirup.account.model;

import com.abhirup.account.constant.AccountType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Account extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long accountId;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private String branchAddress;

    @OneToOne
    @JoinColumn(
        name = "customer_id",
        nullable = false,
        unique = true
    )
    private Customer customer;
}
