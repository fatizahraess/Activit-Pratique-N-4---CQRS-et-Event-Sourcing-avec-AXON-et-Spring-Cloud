package net.essadiki.bankaccountservice2.services;

import lombok.RequiredArgsConstructor;
import net.essadiki.bankaccountservice2.entities.BankAccount;
import net.essadiki.bankaccountservice2.dto.AccountTransactionDTO;
import net.essadiki.bankaccountservice2.queries.*;
import net.essadiki.bankaccountservice2.repositories.*;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountQueryHandler {

    private final BankAccountRepository bankAccountRepository;
    private final AccountTransactionRepository accountTransactionRepository;

    @QueryHandler
    public List<BankAccount> handle(GetAllAccountsQuery query) {
        return bankAccountRepository.findAll();
    }

    @QueryHandler
    public BankAccount handle(GetAccountByIdQuery query) {
        return bankAccountRepository
                .findById(query.accountId())
                .orElseThrow();
    }

    @QueryHandler
    public List<AccountTransactionDTO> handle(
            GetAccountTransactionsQuery query) {

        return accountTransactionRepository
                .findByAccount_AccountIdOrderByTransactionDateDesc(
                        query.accountId()
                )
                .stream()
                .map(t -> new AccountTransactionDTO(
                        t.getId(),
                        t.getAmount(),
                        t.getType(),
                        t.getTransactionDate()
                ))
                .toList();
    }
}