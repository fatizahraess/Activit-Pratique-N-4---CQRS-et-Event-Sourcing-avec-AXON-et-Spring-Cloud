package net.essadiki.bankaccountservice2.events;

public record AccountSuspendedEvent(
        String accountId
) {}