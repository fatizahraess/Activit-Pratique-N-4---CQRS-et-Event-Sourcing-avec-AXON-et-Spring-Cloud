package net.essadiki.bankaccountservice2.controllers;

import lombok.RequiredArgsConstructor;
import net.essadiki.bankaccountservice2.entities.BankAccount;
import net.essadiki.bankaccountservice2.dto.AccountTransactionDTO;
import net.essadiki.bankaccountservice2.queries.*;

import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/accounts")
@RequiredArgsConstructor
public class AccountQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<BankAccount>> getAllAccounts() {
        return queryGateway.query(
                new GetAllAccountsQuery(),
                ResponseTypes.multipleInstancesOf(BankAccount.class)
        );
    }

    @GetMapping("/{accountId}")
    public CompletableFuture<BankAccount> getAccountById(
            @PathVariable("accountId") String accountId) {

        return queryGateway.query(
                new GetAccountByIdQuery(accountId),
                ResponseTypes.instanceOf(BankAccount.class)
        );
    }

    @GetMapping("/{accountId}/transactions")
    public CompletableFuture<List<AccountTransactionDTO>> getTransactions(
            @PathVariable("accountId") String accountId) {

        return queryGateway.query(
                new GetAccountTransactionsQuery(accountId),
                ResponseTypes.multipleInstancesOf(AccountTransactionDTO.class)
        );
    }
}