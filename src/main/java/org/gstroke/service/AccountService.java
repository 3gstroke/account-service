package org.gstroke.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.gstroke.entity.Account;
import org.gstroke.event.dto.TransactionEvent;
import org.gstroke.exception.AccountNotFoundException;
import org.gstroke.exception.InsufficientBalanceException;
import org.gstroke.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account getByAccountNumber(String number) {
        return repository.findByAccountNumber(number)
                .orElseThrow(() -> new AccountNotFoundException(number));
    }

    public List<Account> getByCustomer(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    public boolean hasAvailableBalance(String accountNumber, BigDecimal amount) {
        Account account = getByAccountNumber(accountNumber);
        return account.hasSufficientBalance(amount);
    }



}