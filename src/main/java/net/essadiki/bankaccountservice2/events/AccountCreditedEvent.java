package net.essadiki.bankaccountservice2.events;

import java.math.BigDecimal;

public record AccountCreditedEvent(
        String accountId,
        BigDecimal amount
) {}