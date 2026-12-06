package net.essadiki.bankaccountservice2.aggregates;
import net.essadiki.bankaccountservice2.commands.CreditAccountCommand;
import net.essadiki.bankaccountservice2.commands.DebitAccountCommand;
import net.essadiki.bankaccountservice2.events.AccountCreditedEvent;
import net.essadiki.bankaccountservice2.commands.SuspendAccountCommand;
import net.essadiki.bankaccountservice2.commands.ReactivateAccountCommand;
import net.essadiki.bankaccountservice2.events.AccountSuspendedEvent;
import net.essadiki.bankaccountservice2.events.AccountReactivatedEvent;
import net.essadiki.bankaccountservice2.events.AccountDebitedEvent;
import net.essadiki.bankaccountservice2.commands.AddAccountCommand;
import net.essadiki.bankaccountservice2.events.AccountCreatedEvent;
import net.essadiki.bankaccountservice2.enums.AccountStatus;
import net.essadiki.bankaccountservice2.commands.ActivateAccountCommand;
import net.essadiki.bankaccountservice2.events.AccountActivatedEvent;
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
    @CommandHandler
    public void handle(SuspendAccountCommand command) {

        if (this.status != AccountStatus.ACTIVATED) {
            throw new IllegalStateException(
                    "Only an activated account can be suspended"
            );
        }

        AggregateLifecycle.apply(
                new AccountSuspendedEvent(
                        command.getAccountId()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountSuspendedEvent event) {

        this.status = AccountStatus.SUSPENDED;
    }
    @CommandHandler
    public void handle(ReactivateAccountCommand command) {

        if (this.status != AccountStatus.SUSPENDED) {
            throw new IllegalStateException(
                    "Only a suspended account can be reactivated"
            );
        }

        AggregateLifecycle.apply(
                new AccountReactivatedEvent(
                        command.getAccountId()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountReactivatedEvent event) {

        this.status = AccountStatus.ACTIVATED;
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
    @CommandHandler
    public void handle(CreditAccountCommand command) {

        if (this.status != AccountStatus.ACTIVATED) {
            throw new IllegalStateException(
                    "Account is not activated"
            );
        }

        if (command.getAmount() == null
                || command.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive"
            );
        }

        AggregateLifecycle.apply(
                new AccountCreditedEvent(
                        command.getAccountId(),
                        command.getAmount()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountCreditedEvent event) {

        this.balance = this.balance.add(event.amount());
    }
    @CommandHandler
    public void handle(DebitAccountCommand command) {

        if (this.status != AccountStatus.ACTIVATED) {
            throw new IllegalStateException(
                    "Account is not activated"
            );
        }

        if (command.getAmount() == null
                || command.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive"
            );
        }

        if (this.balance.compareTo(command.getAmount()) < 0) {
            throw new IllegalStateException(
                    "Insufficient balance"
            );
        }

        AggregateLifecycle.apply(
                new AccountDebitedEvent(
                        command.getAccountId(),
                        command.getAmount()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountDebitedEvent event) {

        this.balance = this.balance.subtract(event.amount());
    }

    @CommandHandler
    public void handle(ActivateAccountCommand command) {

        if (this.status != AccountStatus.CREATED) {
            throw new IllegalStateException(
                    "Only a created account can be activated"
            );
        }

        AggregateLifecycle.apply(
                new AccountActivatedEvent(
                        command.getAccountId()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountActivatedEvent event) {

        this.status = AccountStatus.ACTIVATED;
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