package net.essadiki.bankaccountservice2.controllers;

import lombok.RequiredArgsConstructor;
import net.essadiki.bankaccountservice2.services.AccountSseService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/events/accounts")
@RequiredArgsConstructor
public class AccountSseController {

    private final AccountSseService sseService;

    @GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribe() {
        return sseService.subscribe();
    }
}