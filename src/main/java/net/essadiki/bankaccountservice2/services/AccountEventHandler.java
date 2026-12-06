package net.essadiki.bankaccountservice2.services;

import lombok.RequiredArgsConstructor;
import net.essadiki.bankaccountservice2.entities.BankAccount;
import net.essadiki.bankaccountservice2.entities.AccountTransaction;
import net.essadiki.bankaccountservice2.enums.AccountStatus;
import net.essadiki.bankaccountservice2.enums.TransactionType;
import net.essadiki.bankaccountservice2.events.*;
import net.essadiki.bankaccountservice2.repositories.BankAccountRepository;
import net.essadiki.bankaccountservice2.repositories.AccountTransactionRepository;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.Timestamp;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Transactional
@ProcessingGroup("account-projection")
public class AccountEventHandler {

    private final BankAccountRepository bankAccountRepository;

    private final AccountTransactionRepository
            accountTransactionRepository;
    @EventHandler
    public void on(AccountCreatedEvent event) {

        BankAccount account = BankAccount.builder()
                .accountId(event.accountId())
                .balance(event.initialBalance())
                .currency(event.currency())
                .status(AccountStatus.CREATED)
                .build();

        bankAccountRepository.save(account);
    }
    @EventHandler
    public void on(AccountActivatedEvent event) {

        BankAccount account = bankAccountRepository
                .findById(event.accountId())
                .orElseThrow();

        account.setStatus(AccountStatus.ACTIVATED);

        bankAccountRepository.save(account);
    }
    @EventHandler
    public void on(
            AccountCreditedEvent event,
            @Timestamp Instant timestamp,
            EventMessage<?> message) {

        if (accountTransactionRepository.existsById(
                message.getIdentifier())) {
            return;
        }

        BankAccount account = bankAccountRepository
                .findById(event.accountId())
                .orElseThrow();

        account.setBalance(
                account.getBalance().add(event.amount())
        );

        bankAccountRepository.save(account);

        AccountTransaction transaction =
                AccountTransaction.builder()
                        .id(message.getIdentifier())
                        .amount(event.amount())
                        .type(TransactionType.CREDIT)
                        .transactionDate(timestamp)
                        .account(account)
                        .build();

        accountTransactionRepository.save(transaction);
    }
    @EventHandler
    public void on(
            AccountDebitedEvent event,
            @Timestamp Instant timestamp,
            EventMessage<?> message) {

        if (accountTransactionRepository.existsById(
                message.getIdentifier())) {
            return;
        }

        BankAccount account = bankAccountRepository
                .findById(event.accountId())
                .orElseThrow();

        account.setBalance(
                account.getBalance().subtract(event.amount())
        );

        bankAccountRepository.save(account);

        AccountTransaction transaction =
                AccountTransaction.builder()
                        .id(message.getIdentifier())
                        .amount(event.amount())
                        .type(TransactionType.DEBIT)
                        .transactionDate(timestamp)
                        .account(account)
                        .build();

        accountTransactionRepository.save(transaction);
    }
    @EventHandler
    public void on(AccountSuspendedEvent event) {

        BankAccount account = bankAccountRepository
                .findById(event.accountId())
                .orElseThrow();

        account.setStatus(AccountStatus.SUSPENDED);

        bankAccountRepository.save(account);
    }
    @EventHandler
    public void on(AccountReactivatedEvent event) {

        BankAccount account = bankAccountRepository
                .findById(event.accountId())
                .orElseThrow();

        account.setStatus(AccountStatus.ACTIVATED);

        bankAccountRepository.save(account);
    }

}