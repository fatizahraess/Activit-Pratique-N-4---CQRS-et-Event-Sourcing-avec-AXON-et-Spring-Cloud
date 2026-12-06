package net.essadiki.bankaccountservice2.repositories;

import net.essadiki.bankaccountservice2.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository
        extends JpaRepository<BankAccount, String> {
}