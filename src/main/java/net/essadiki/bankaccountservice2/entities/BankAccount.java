package net.essadiki.bankaccountservice2.entities;

import jakarta.persistence.*;
import lombok.*;
import net.essadiki.bankaccountservice2.enums.AccountStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "bank_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {

    @Id
    private String accountId;

    private BigDecimal balance;

    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountStatus status;
}