package net.essadiki.bankaccountservice2.events;

import java.math.BigDecimal;

public record AccountDebitedEvent(
        String accountId,
        BigDecimal amount
) {}