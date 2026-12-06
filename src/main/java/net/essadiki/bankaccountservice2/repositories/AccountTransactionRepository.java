package net.essadiki.bankaccountservice2.repositories;

import net.essadiki.bankaccountservice2.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountTransactionRepository
        extends JpaRepository<AccountTransaction, String> {

    List<AccountTransaction>
    findByAccount_AccountIdOrderByTransactionDateDesc(
            String accountId
    );
}