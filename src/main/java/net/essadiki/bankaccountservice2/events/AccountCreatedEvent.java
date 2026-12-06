package net.essadiki.bankaccountservice2.events;

import java.math.BigDecimal;

public record AccountCreatedEvent(
        String accountId,
        BigDecimal initialBalance,
        String currency
) {}