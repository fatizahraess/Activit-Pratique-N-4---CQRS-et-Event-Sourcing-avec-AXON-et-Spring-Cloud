package net.essadiki.bankaccountservice2.controllers;

import net.essadiki.bankaccountservice2.commands.AddAccountCommand;
import net.essadiki.bankaccountservice2.dto.AddAccountRequestDTO;
import net.essadiki.bankaccountservice2.commands.ActivateAccountCommand;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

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