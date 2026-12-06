package net.essadiki.bankaccountservice2.controllers;
import net.essadiki.bankaccountservice2.commands.SuspendAccountCommand;
import net.essadiki.bankaccountservice2.commands.ReactivateAccountCommand;
import net.essadiki.bankaccountservice2.commands.AddAccountCommand;
import net.essadiki.bankaccountservice2.dto.AddAccountRequestDTO;
import net.essadiki.bankaccountservice2.commands.ActivateAccountCommand;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import net.essadiki.bankaccountservice2.commands.CreditAccountCommand;
import net.essadiki.bankaccountservice2.commands.DebitAccountCommand;
import net.essadiki.bankaccountservice2.dto.CreditAccountRequestDTO;
import net.essadiki.bankaccountservice2.dto.DebitAccountRequestDTO;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
@AllArgsConstructor
public class AccountCommandController {

    private final CommandGateway commandGateway;
    @PutMapping("/{accountId}/activate")
    public CompletableFuture<Void> activateAccount(
            @PathVariable("accountId") String accountId) {

        return commandGateway.send(
                new ActivateAccountCommand(accountId)
        );
    }
    @PutMapping("/{accountId}/suspend")
    public CompletableFuture<Void> suspendAccount(
            @PathVariable("accountId") String accountId) {

        return commandGateway.send(
                new SuspendAccountCommand(accountId)
        );
    }
    @PutMapping("/{accountId}/reactivate")
    public CompletableFuture<Void> reactivateAccount(
            @PathVariable("accountId") String accountId) {

        return commandGateway.send(
                new ReactivateAccountCommand(accountId)
        );
    }
    @PutMapping("/{accountId}/credit")
    public CompletableFuture<Void> creditAccount(
            @PathVariable("accountId") String accountId,
            @RequestBody CreditAccountRequestDTO request) {

        return commandGateway.send(
                new CreditAccountCommand(
                        accountId,
                        request.getAmount()
                )
        );
    }
    @PutMapping("/{accountId}/debit")
    public CompletableFuture<Void> debitAccount(
            @PathVariable("accountId") String accountId,
            @RequestBody DebitAccountRequestDTO request) {

        return commandGateway.send(
                new DebitAccountCommand(
                        accountId,
                        request.getAmount()
                )
        );
    }
    @PostMapping
    public CompletableFuture<String> addAccount(
            @RequestBody AddAccountRequestDTO request) {

        String accountId = UUID.randomUUID().toString();

        return commandGateway.send(
                new AddAccountCommand(
                        accountId,
                        request.getInitialBalance(),
                        request.getCurrency()
                )
        );
    }
}