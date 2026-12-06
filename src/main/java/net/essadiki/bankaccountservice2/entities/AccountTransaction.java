package net.essadiki.bankaccountservice2.entities;

import jakarta.persistence.*;
import lombok.*;
import net.essadiki.bankaccountservice2.enums.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "account_transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountTransaction {

    @Id
    private String id;

    private BigDecimal amount;

    private Instant transactionDate;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private BankAccount account;
}