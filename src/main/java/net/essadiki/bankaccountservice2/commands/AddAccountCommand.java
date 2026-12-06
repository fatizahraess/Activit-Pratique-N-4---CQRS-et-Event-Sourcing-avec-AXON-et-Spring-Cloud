package net.essadiki.bankaccountservice2.commands;

import lombok.Value;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

@Value
public class AddAccountCommand {

    @TargetAggregateIdentifier
    String accountId;

    BigDecimal initialBalance;

    String currency;
}