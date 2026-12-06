package net.essadiki.bankaccountservice2.aggregates;

import net.essadiki.bankaccountservice2.commands.AddAccountCommand;
import net.essadiki.bankaccountservice2.events.AccountCreatedEvent;
import net.essadiki.bankaccountservice2.enums.AccountStatus;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
public class AccountAggregate {

    @AggregateIdentifier
    private String accountId;

    private BigDecimal balance;
    private String currency;
    private AccountStatus status;

    public AccountAggregate() {
    }

    // Fonction de décision
    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {

        if (command.getInitialBalance() == null
                || command.getInitialBalance().signum() < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative or null"
            );
        }

        if (command.getCurrency() == null
                || command.getCurrency().isBlank()) {
            throw new IllegalArgumentException(
                    "Currency is required"
            );
        }

        AggregateLifecycle.apply(
                new AccountCreatedEvent(
                        command.getAccountId(),
                        command.getInitialBalance(),
                        command.getCurrency()
                )
        );
    }

    // Fonction d'évolution
    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {

        this.accountId = event.accountId();
        this.balance = event.initialBalance();
        this.currency = event.currency();
        this.status = AccountStatus.CREATED;
    }
}