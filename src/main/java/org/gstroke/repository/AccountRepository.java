package org.gstroke.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.gstroke.entity.Account;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AccountRepository implements PanacheRepository<Account> {

    public Optional<Account> findByAccountNumber(String number) {
        return find("accountNumber", number).firstResultOptional();
    }

    public List<Account> findByCustomerId(Long customerId) {
        return list("customerId", customerId);
    }
}