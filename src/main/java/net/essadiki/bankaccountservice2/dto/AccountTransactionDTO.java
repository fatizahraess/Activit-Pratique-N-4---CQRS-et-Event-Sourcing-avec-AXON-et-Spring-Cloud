package net.essadiki.bankaccountservice2.dto;

import net.essadiki.bankaccountservice2.enums.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;

public record AccountTransactionDTO(
        String id,
        BigDecimal amount,
        TransactionType type,
        Instant transactionDate
) {}