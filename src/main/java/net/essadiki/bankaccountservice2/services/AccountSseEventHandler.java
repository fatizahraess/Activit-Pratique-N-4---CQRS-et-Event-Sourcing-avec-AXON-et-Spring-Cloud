package net.essadiki.bankaccountservice2.services;

import lombok.RequiredArgsConstructor;
import net.essadiki.bankaccountservice2.events.*;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@ProcessingGroup("account-sse")
public class AccountSseEventHandler {

    private final AccountSseService sseService;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        sseService.publish(event);
    }

    @EventHandler
    public void on(AccountActivatedEvent event) {
        sseService.publish(event);
    }

    @EventHandler
    public void on(AccountCreditedEvent event) {
        sseService.publish(event);
    }

    @EventHandler
    public void on(AccountDebitedEvent event) {
        sseService.publish(event);
    }

    @EventHandler
    public void on(AccountSuspendedEvent event) {
        sseService.publish(event);
    }

    @EventHandler
    public void on(AccountReactivatedEvent event) {
        sseService.publish(event);
    }
}