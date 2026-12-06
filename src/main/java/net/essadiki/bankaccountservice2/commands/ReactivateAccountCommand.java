package net.essadiki.bankaccountservice2.commands;

import lombok.Value;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Value
public class ReactivateAccountCommand {

    @TargetAggregateIdentifier
    String accountId;
}